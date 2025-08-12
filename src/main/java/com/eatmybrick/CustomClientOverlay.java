package com.eatmybrick;

import net.runelite.api.Client;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayPriority;

import javax.imageio.ImageIO;
import javax.inject.Inject;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class CustomClientOverlay extends Overlay
{
    @Inject private Client client;
    @Inject private CustomClientConfig config;

    private BufferedImage cachedImage;
    private String cachedPath;
    private long cachedLastModified;

    @Inject
    public CustomClientOverlay()
    {
        setPosition(OverlayPosition.DYNAMIC);
        setLayer(OverlayLayer.UNDER_WIDGETS);
        setPriority(OverlayPriority.HIGH);
    }

    void clearCache()
    {
        cachedImage = null;
        cachedPath = null;
        cachedLastModified = 0L;
    }

    private void ensureImageLoaded()
    {
        final String path = config.imagePath();
        if (path != null && !path.isEmpty())
        {
            try
            {
                File f = new File(path);
                if (f.exists())
                {
                    long lm = f.lastModified();
                    if (!path.equals(cachedPath) || cachedImage == null || lm != cachedLastModified)
                    {
                        cachedImage = ImageIO.read(f);
                        cachedPath = path;
                        cachedLastModified = lm;
                    }
                    return;
                }
            }
            catch (Exception ignored) { }
        }

        // No valid external file ⇒ no image; fallback color will be used in render()
        cachedImage = null;
        cachedPath = null;
        cachedLastModified = 0L;
    }

    @Override
    public Dimension render(Graphics2D g)
    {
        final int vx = client.getViewportXOffset();
        final int vy = client.getViewportYOffset();
        final int vw = client.getViewportWidth();
        final int vh = client.getViewportHeight();

        final Dimension real = client.getRealDimensions();
        if (real == null) { return null; }
        final int canvasW = real.width;
        final int canvasH = real.height;

        if (vw <= 0 || vh <= 0 || canvasW <= 0 || canvasH <= 0)
        {
            return null;
        }

        final int sidebarX = vx + vw;
        final int sidebarW = canvasW - sidebarX;
        if (sidebarW <= 0)
        {
            return null;
        }

        // Always bind to Canvas (top to bottom of the client window)
        final int yTop = 0;
        final int fillH = canvasH;

        final int offsetX = clamp(config.imageOffsetX(), -10000, 10000);
        final int offsetY = clamp(config.imageOffsetY(), -10000, 10000);

        ensureImageLoaded();

        int alpha = clamp(config.imageOpacity(), 0, 255);
        final Composite prevComp = g.getComposite();
        final Shape prevClip = g.getClip();
        g.setComposite(AlphaComposite.SrcOver.derive(alpha / 255f));

        final Rectangle clip = new Rectangle(sidebarX, yTop, sidebarW, fillH);
        g.setClip(clip);

        if (cachedImage == null)
        {
            Color fb = config.fallbackColor();
            g.setColor(new Color(fb.getRed(), fb.getGreen(), fb.getBlue(), alpha));
            g.fillRect(sidebarX, yTop, sidebarW, fillH);
            g.setComposite(prevComp);
            g.setClip(prevClip);
            return null;
        }

        switch (config.imageMode())
        {
            case TILE:
            {
                final TexturePaint tp = new TexturePaint(
                        cachedImage,
                        new Rectangle(sidebarX + offsetX, yTop + offsetY, cachedImage.getWidth(), cachedImage.getHeight())
                );
                final Paint old = g.getPaint();
                g.setPaint(tp);
                g.fillRect(sidebarX, yTop, sidebarW, fillH);
                g.setPaint(old);
                break;
            }
            case STRETCH:
            {
                g.drawImage(cachedImage, sidebarX + offsetX, yTop + offsetY, sidebarW, fillH, null);
                break;
            }
            case FIT:
            case FILL:
            default:
            {
                int iw = cachedImage.getWidth(), ih = cachedImage.getHeight();
                if (iw > 0 && ih > 0)
                {
                    double sx = sidebarW / (double) iw;
                    double sy = fillH    / (double) ih;
                    double s  = (config.imageMode() == CustomClientConfig.ImageMode.FILL)
                            ? Math.max(sx, sy)
                            : Math.min(sx, sy);

                    int dw = (int)Math.round(iw * s);
                    int dh = (int)Math.round(ih * s);
                    int dx = sidebarX + (sidebarW - dw) / 2 + offsetX;
                    int dy = yTop    + (fillH - dh) / 2    + offsetY;
                    g.drawImage(cachedImage, dx, dy, dw, dh, null);
                }
                break;
            }
        }

        g.setComposite(prevComp);
        g.setClip(prevClip);
        return null;
    }

    private static int clamp(int v, int lo, int hi)
    {
        return Math.max(lo, Math.min(hi, v));
    }
}

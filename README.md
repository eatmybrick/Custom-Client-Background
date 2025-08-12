# Custom Client Background

Draw a custom image to the left of the RuneLite sidebar (the column with the minimap \& inventory). Supports Stretch / Fit / Fill / Tile, opacity, and fine X/Y offsets (negative allowed). Image is loaded from an absolute file path; if it can’t be read, a solid, user defined fallback color is used.
## 
- Intended for use alongside Fixed Resizable Hybrid plugin (https://github.com/Lapask/fixed-resizable-hybrid)


<img width="2560" height="1370" alt="new" src="https://github.com/user-attachments/assets/b7cfaf50-0e35-47ff-8d37-00f895ad76bc" />

*Image seen in screenshot does NOT ship with plugin, the user must provide an absolute file path.


## Features

- **Image modes:** Stretch, Fit, Fill, Tile

- **Offsets:** X/Y (negative & positive)

- **Opacity:** 0–255

- **Fallback color** if image fails to load

- **No bundled assets;** uses your **absolute image path**


## Why this plugin exists

When using the Fixed Resizable Hybrid plugin together with RuneLite’s Stretched Mode plugin (to scale the UI), the area to the left of the RuneLite sidebar often turns into a big, brown background in between the Mini Map and    Inventory UI widgets. Resource packs often make this look even worse.
  
This plugin lets you beautify that strip by either:

- Showing a custom solid color, or

- Overlaying a custom image from your own system,

…behind the minimap & inventory, with Stretch/Fit/Fill/Tile modes, opacity, and X/Y offsets. 

It’s designed to pair with Fixed Resizable Hybrid so scaled UIs don’t leave you with a distracting brown void.



## Notes

- The image stays beneath widgets; it doesn’t change hitboxes or block clicks.

- If the sidebar is hidden/resized, the overlay keeps to the sidebar column.

- Leave **Image path** blank to show only the fallback color.

- RuneLite grey is #282828, if you just want the strip to match the client sidebar and borders.

- Make sure the **Image Path** field does NOT include the " at either end of the path. It should look like this - <img width="288" height="65" alt="image" src="https://github.com/user-attachments/assets/1f218d97-40b7-4a95-b12d-14bc114bc322" />

- Once you've pasted an absolute path you may have to click one of the x or y offset arrows (or opacity arrows) for the image to load at first.

- The custom image I created in the screenshot is here - https://i.imgur.com/MgiZlNq.png if you'd like to just use that (it will need the y axis adjusted)
####

## Contact
Feel free to contact me on Discord with any questions on how it works, or anything else really - (ID: Sleefman)

##

Built by eatmybrick, with (a lot of) assistance from ChatGPT.

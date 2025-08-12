# Custom Client Background

Draw a custom image to the left of the RuneLite sidebar (the column with the minimap \& inventory). Supports Stretch / Fit / Fill / Tile, opacity, and fine X/Y offsets (negative allowed). Image is loaded from an absolute file path; if it can’t be read, a solid fallback color is used.


<img width="2560" height="1370" alt="new" src="https://github.com/user-attachments/assets/ceda6872-993a-40a8-aa3d-d904fa595db4" />
*Image seen in screenshot does NOT ship with plugin, the user must provide an absolute file path.


## Features

- Renders \*\*behind\*\* the RuneLite sidebar (UNDER\_WIDGETS)

- \*\*Image modes:\*\* Stretch, Fit, Fill, Tile

- \*\*Offsets:\*\* X/Y (negative \& positive)

- \*\*Opacity:\*\* 0–255

- \*\*Fallback color\*\* if image fails to load

- No bundled assets; uses your \*\*absolute image path\*\*



## Notes

- Intended for use alongside Fixed Resizable Hybrid plugin (https://github.com/Lapask/fixed-resizable-hybrid)

- The image stays beneath widgets; it doesn’t change hitboxes or block clicks.

- If the sidebar is hidden/resized, the overlay keeps to the sidebar column.

- Leave \*\*Image path\*\* blank to show only the fallback color.


## Contact
Feel free to contact me on Discord about anything (ID: Sleefman)



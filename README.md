\# Custom Client Background



Draw a custom image to the left of the RuneLite sidebar (the column with the minimap \& inventory). Supports Stretch / Fit / Fill / Tile, opacity, and fine X/Y offsets (negative allowed). Image is loaded from an absolute file path; if it can’t be read, a solid fallback color is used.



\## Features

\- Renders \*\*behind\*\* the RuneLite sidebar (UNDER\_WIDGETS)

\- \*\*Image modes:\*\* Stretch, Fit, Fill, Tile

\- \*\*Offsets:\*\* X/Y (negative \& positive)

\- \*\*Opacity:\*\* 0–255

\- \*\*Fallback color\*\* if image fails to load

\- No bundled assets; uses your \*\*absolute image path\*\*





\## Notes

\- The image stays beneath widgets; it doesn’t change hitboxes or block clicks.

\- If the sidebar is hidden/resized, the overlay keeps to the sidebar column.

\- Leave \*\*Image path\*\* blank to show only the fallback color.



\## Build from source (dev)

Requirements: Java 11, Gradle (wrapper included).



```bash

\# build

.\\gradlew.bat build



\# run (Application run config recommended)

\# Main class: com.eatmybrick.DevLauncher

\# VM options: -ea




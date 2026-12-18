# MP Launch Pad Redirect

This mod reimplements Mindustry v8's redirect control so that non-host teammates can request Launch Pad redirects
from a Landing Pad's configuration menu, without relying on the host to perform the action manually in campaigns.

## Limitations and compatibility

- Redirects only work in campaign games.
- The destination is always the current sector; this mod does not provide an arbitrary destination picker.
- Requests that find no eligible exporting sectors make no changes.
- The mod does not currently display a success message or redirected-sector count to the requesting client.
- The mod replaces the Landing Pad’s configuration UI implementation. Other mods that replace the same behavior may conflict.

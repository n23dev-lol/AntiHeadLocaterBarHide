# AntiHeadLocaterBarHide

A Paper / Purpur **1.21.11** plugin that stops mob heads and player heads from hiding you on the locator bar.

| Wearing / doing | Hidden from locator bar? |
| --- | --- |
| Mob head or player head | No |
| Invisibility | Yes |
| Sneaking | Yes (vanilla) |
| Carved pumpkin | Yes (change in config) |

## Install

1. Download the jar from [Releases](https://github.com/n23dev-lol/AntiHeadLocaterBarHide/releases/latest).
2. Put it in your server's `plugins` folder.
3. Restart the server.

## Config

`plugins/AntiHeadLocaterBarHide/config.yml`

```yaml
carved-pumpkin-hides: true
```

## Build

Requires Java 21 and Maven: `mvn package`

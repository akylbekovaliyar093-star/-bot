# Parkour Bot

Minecraft Forge mod for a parkour-learning bot.

## Target
- Minecraft: 1.21.11
- Mod version: 0.1.0
- Build: GitHub Actions

## First milestone
- A parkour selection tool for marking a 3D area.
- Controls to spawn the bot, choose a destination, start route search, and stop it.
- The bot scans the selected area and builds a route from reachable platforms.
- The bot attempts the route and records each attempt.
- The attempt history is kept in one table.

## Learning and rewards
- A new parkour starts with red armor and a fresh parkour-specific attempt counter.
- Armor gradually changes toward yellow by attempt 50, then toward light green.
- The bot records successful and failed jumps and improves its route choices.
- Ordinary jump rewards:
  - 1 block: 1.00 carrot
  - 2 blocks: 2.50 carrots
  - 3 blocks: 3.75 carrots
  - 4 blocks: 4.65 carrots
  - 5 blocks: 12.50 carrots
- Neo jump rewards:
  - 1 block: 7.80 carrots
  - 2 blocks: 17.75 carrots
  - 3 blocks: 22.50 carrots
- The timer and current-attempt carrots reset if the bot falls to the bottom of the selected area.
- Long-term learned skills are preserved.
- All attempts appear in one persistent table with time, carrots, jumps, Neo jumps, and result.

## Development notes
The first implementation milestone will focus on the selection tool, bot controls, route scanning, and a reliable attempt-history data model. Jump physics and adaptive learning will be added in stages and tested in-game.

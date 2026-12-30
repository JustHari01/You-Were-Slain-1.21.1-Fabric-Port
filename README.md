# You Were Slain (UNOFFICIAL)

Build with Gradle 8.14.3 and JDK 21 using `gradle build`. Run `gradle deathTest` for timer and fallback tests.

Updated death screen hooks for 1.21.1, guarded against duplicate respawn requests and restored hidden HUD state on exit. Countdown and fallback tests passed. Pre-launch checks loaded the death screen class and default configuration. In-world death, rendering and multiplayer remain untested.

Set the death message, text colors, background gradient and fade effects. Show your score or coordinates on the death screen, or display the coordinates in your own chat after respawning.

The default countdown is 15 seconds. Change it from 1 to 100 seconds or disable automatic respawn. If both buttons are hidden and the timer is off, a fallback button keeps the screen usable. Enable the Shift shortcut to reveal a hidden respawn button by holding Shift for 1.5 seconds.

Install on the client with Minecraft 1.21.1, Java 21, Fabric Loader 0.16.14 or later, Fabric API and YetAnotherConfigLib 3.5.0 or later for Fabric 1.21.1. Install Mod Menu to edit settings in game. The included sound is silent until replaced by a resource pack.

Unofficial port of You Were Slain by Superkat32, distributed under the MIT license.

Original project: https://modrinth.com/mod/you-were-slain

Port source: https://github.com/JustHari01/You-Were-Slain-1.21.1-Fabric-Port

AI tools assisted with porting, testing, icon preparation and documentation.

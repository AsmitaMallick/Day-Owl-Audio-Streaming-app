package com.example.dayowl.ui.robot

/** What the robot is doing. One state at a time; [RobotAnimationController] decides which. */
enum class RobotAnimationState {
    WELCOME, IDLE, BLINK, LOOK_AROUND, WALK, WAVE, HOSTING, SEARCHING, CONNECTED, DANCE, THINKING, GOODBYE;

    /** One-shot gestures play once; everything else loops until the state changes. */
    val loops: Boolean get() = this !in setOf(WELCOME, BLINK, WAVE, GOODBYE)
}

/** Scene dressing that belongs to a screen, independent of the animation state. */
enum class RobotProp { NONE, TRANSMITTER, SPEAKER, BINOCULARS, HEADPHONES }

/** App moments the robot reacts to. Screens report these; they never pick states directly. */
enum class RobotEvent {
    HOME, HOST_SETUP, HOSTING_STARTED, HOSTING, DISCOVERY, HOST_FOUND,
    CONNECTED, RECONNECTING, DISCONNECTED, NOTHING_FOUND, SESSION_ENDED, IDLE
}

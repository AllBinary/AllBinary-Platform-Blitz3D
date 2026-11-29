; jpackage org.allbinary.input.motion.gesture.observer
; jinterface MotionGestureEventListener extends BaseMotionGestureEventListener
; jabstract MotionGestureEventListener onPressedMotionGestureEvent_1
; jabstract MotionGestureEventListener onUpMotionGestureEvent_1
; jabstract MotionGestureEventListener onDownMotionGestureEvent_1
; jabstract MotionGestureEventListener onLeftMotionGestureEvent_1
; jabstract MotionGestureEventListener onRightMotionGestureEvent_1
; jabstract MotionGestureEventListener onDiagonalDownRightMotionGestureEvent_1
; jabstract MotionGestureEventListener onDiagonalDownLeftMotionGestureEvent_1
; jabstract MotionGestureEventListener onDiagonalUpRightMotionGestureEvent_1
; jabstract MotionGestureEventListener onDiagonalUpLeftMotionGestureEvent_1
; jabstract MotionGestureEventListener released_1
Global MotionGestureEventListener__sinit% = 0
Function MotionGestureEventListener__clinit%()
    If (MotionGestureEventListener__sinit <> 0) Then
        Return 0
    EndIf
    MotionGestureEventListener__sinit = 1
    Return 0
    Return 0
End Function


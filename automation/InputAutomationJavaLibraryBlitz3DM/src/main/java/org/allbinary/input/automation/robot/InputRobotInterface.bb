; jpackage org.allbinary.input.automation.robot
; jinterface InputRobotInterface
; jabstract InputRobotInterface getName_0
; jabstract InputRobotInterface getHelpSet_0
; jabstract InputRobotInterface createScreenCapture_1
; jabstract InputRobotInterface delay_1
; jabstract InputRobotInterface getAutoDelay_0
; jabstract InputRobotInterface getPixelColor_2
; jabstract InputRobotInterface isAutoWaitForIdle_0
; jabstract InputRobotInterface keyPress_1
; jabstract InputRobotInterface keyRelease_1
; jabstract InputRobotInterface getMousePoint_0
; jabstract InputRobotInterface mouseMove_2
; jabstract InputRobotInterface mousePress_1
; jabstract InputRobotInterface mouseRelease_1
; jabstract InputRobotInterface mouseWheel_1
; jabstract InputRobotInterface setAutoDelay_1
; jabstract InputRobotInterface setAutoWaitForIdle_1
; jabstract InputRobotInterface toString_0
; jabstract InputRobotInterface waitForIdle_0
; jabstract InputRobotInterface mouseMove_1
; jabstract InputRobotInterface mouseMoveToTarget_1
; jabstract InputRobotInterface mouseMoveToTarget_3
Global InputRobotInterface__sinit% = 0
Function InputRobotInterface__clinit%()
    If (InputRobotInterface__sinit <> 0) Then
        Return 0
    EndIf
    InputRobotInterface__sinit = 1
    Return 0
    Return 0
End Function


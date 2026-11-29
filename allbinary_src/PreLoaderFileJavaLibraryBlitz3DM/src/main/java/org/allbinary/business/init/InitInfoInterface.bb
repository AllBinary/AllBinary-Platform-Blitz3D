; jpackage org.allbinary.business.init
; jinterface InitInfoInterface
; jabstract InitInfoInterface isTesting_0
; jabstract InitInfoInterface getTesting_0
; jabstract InitInfoInterface getTestHtmlPath_0
; jabstract InitInfoInterface getMainPath_0
; jabstract InitInfoInterface setTesting_1
; jabstract InitInfoInterface setTestHtmlPath_1
; jabstract InitInfoInterface setMainPath_1
; jabstract InitInfoInterface isTestingValid_1
; jabstract InitInfoInterface isTestHtmlPathValid_1
; jabstract InitInfoInterface isMainPathValid_1
Global InitInfoInterface__sinit% = 0
Function InitInfoInterface__clinit%()
    If (InitInfoInterface__sinit <> 0) Then
        Return 0
    EndIf
    InitInfoInterface__sinit = 1
    Return 0
    Return 0
End Function


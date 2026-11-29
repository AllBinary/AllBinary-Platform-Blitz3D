; jpackage org.allbinary.media.audio
; jinterface SoundsFactoryInterface
; jabstract SoundsFactoryInterface init_0
; jabstract SoundsFactoryInterface getSoundInterfaceArray_0
; jabstract SoundsFactoryInterface setInitialized_1
; jabstract SoundsFactoryInterface isInitialized_0
Global SoundsFactoryInterface__sinit% = 0
Function SoundsFactoryInterface__clinit%()
    If (SoundsFactoryInterface__sinit <> 0) Then
        Return 0
    EndIf
    SoundsFactoryInterface__sinit = 1
    Return 0
    Return 0
End Function


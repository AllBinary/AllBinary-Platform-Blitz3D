; jpackage org.allbinary.media.audio
; jinterface SoundInterface
; jabstract SoundInterface getResource_0
; jabstract SoundInterface getPlayerP_0
; jabstract SoundInterface init_0
Global SoundInterface__sinit% = 0
Function SoundInterface__clinit%()
    If (SoundInterface__sinit <> 0) Then
        Return 0
    EndIf
    SoundInterface__sinit = 1
    Return 0
    Return 0
End Function


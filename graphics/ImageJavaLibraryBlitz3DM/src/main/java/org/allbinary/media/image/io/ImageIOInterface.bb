; jpackage org.allbinary.media.image.io
; jinterface ImageIOInterface
; jabstract ImageIOInterface save_1
Global ImageIOInterface__sinit% = 0
Function ImageIOInterface__clinit%()
    If (ImageIOInterface__sinit <> 0) Then
        Return 0
    EndIf
    ImageIOInterface__sinit = 1
    Return 0
    Return 0
End Function


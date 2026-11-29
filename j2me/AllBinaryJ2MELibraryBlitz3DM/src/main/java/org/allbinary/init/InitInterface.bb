; jpackage org.allbinary.init
; jinterface InitInterface
; jabstract InitInterface init_0
Global InitInterface__sinit% = 0
Function InitInterface__clinit%()
    If (InitInterface__sinit <> 0) Then
        Return 0
    EndIf
    InitInterface__sinit = 1
    Return 0
    Return 0
End Function


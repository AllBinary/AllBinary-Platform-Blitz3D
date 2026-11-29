; jpackage org.allbinary.vector
; jinterface VectorInterface
; jabstract VectorInterface getPoints_1
; jabstract VectorInterface setPoints_1
Global VectorInterface__sinit% = 0
Function VectorInterface__clinit%()
    If (VectorInterface__sinit <> 0) Then
        Return 0
    EndIf
    VectorInterface__sinit = 1
    Return 0
    Return 0
End Function


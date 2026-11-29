; jpackage javax.microedition.khronos.opengles
; jinterface GL11 extends GL10
Global GL11__sinit% = 0
Function GL11__clinit%()
    If (GL11__sinit <> 0) Then
        Return 0
    EndIf
    GL11__sinit = 1
    Return 0
    Return 0
End Function


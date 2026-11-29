; jpackage org.allbinary.graphics.j2me.workarea.canvas.event
; jinterface MyCanvasEventListener
; jabstract MyCanvasEventListener delete_1
; jabstract MyCanvasEventListener duplicate_1
; jabstract MyCanvasEventListener select_1
; jabstract MyCanvasEventListener rotate_1
; jabstract MyCanvasEventListener explode_1
; jabstract MyCanvasEventListener autoExplode_1
; jabstract MyCanvasEventListener center_1
Global MyCanvasEventListener__sinit% = 0
Function MyCanvasEventListener__clinit%()
    If (MyCanvasEventListener__sinit <> 0) Then
        Return 0
    EndIf
    MyCanvasEventListener__sinit = 1
    Return 0
    Return 0
End Function


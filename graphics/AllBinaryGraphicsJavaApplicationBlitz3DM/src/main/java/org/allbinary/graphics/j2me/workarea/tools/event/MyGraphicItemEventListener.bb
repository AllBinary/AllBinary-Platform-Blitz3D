; jpackage org.allbinary.graphics.j2me.workarea.tools.event
; jinterface MyGraphicItemEventListener
; jabstract MyGraphicItemEventListener delete_1
; jabstract MyGraphicItemEventListener duplicate_1
; jabstract MyGraphicItemEventListener rotate_1
; jabstract MyGraphicItemEventListener highlight_1
; jabstract MyGraphicItemEventListener deselect_1
Global MyGraphicItemEventListener__sinit% = 0
Function MyGraphicItemEventListener__clinit%()
    If (MyGraphicItemEventListener__sinit <> 0) Then
        Return 0
    EndIf
    MyGraphicItemEventListener__sinit = 1
    Return 0
    Return 0
End Function


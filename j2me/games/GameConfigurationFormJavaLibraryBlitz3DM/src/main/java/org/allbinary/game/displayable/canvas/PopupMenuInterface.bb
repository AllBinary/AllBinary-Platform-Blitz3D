; jpackage org.allbinary.game.displayable.canvas
; jinterface PopupMenuInterface
; jabstract PopupMenuInterface popupMenu_0
; jabstract PopupMenuInterface closeMenu_0
; jabstract PopupMenuInterface toggleMenu_0
Global PopupMenuInterface__sinit% = 0
Function PopupMenuInterface__clinit%()
    If (PopupMenuInterface__sinit <> 0) Then
        Return 0
    EndIf
    PopupMenuInterface__sinit = 1
    Return 0
    Return 0
End Function


; jpackage org.allbinary.game.tick
; jinterface TickableInterface extends NamedInterface
; jabstract TickableInterface processTick_1
Global TickableInterface__sinit% = 0
Function TickableInterface__clinit%()
    If (TickableInterface__sinit <> 0) Then
        Return 0
    EndIf
    TickableInterface__sinit = 1
    Return 0
    Return 0
End Function


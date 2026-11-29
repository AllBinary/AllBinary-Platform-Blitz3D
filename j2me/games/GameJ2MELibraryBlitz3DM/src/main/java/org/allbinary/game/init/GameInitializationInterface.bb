; jpackage org.allbinary.game.init
; jinterface GameInitializationInterface
; jabstract GameInitializationInterface init_3
Global GameInitializationInterface__sinit% = 0
Function GameInitializationInterface__clinit%()
    If (GameInitializationInterface__sinit <> 0) Then
        Return 0
    EndIf
    GameInitializationInterface__sinit = 1
    Return 0
    Return 0
End Function


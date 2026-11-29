; jpackage org.allbinary.physics.movement
; jinterface MovementInterface
; jabstract MovementInterface init_3
; jabstract MovementInterface process_1
; jabstract MovementInterface stop_0
Global MovementInterface__sinit% = 0
Function MovementInterface__clinit%()
    If (MovementInterface__sinit <> 0) Then
        Return 0
    EndIf
    MovementInterface__sinit = 1
    Return 0
    Return 0
End Function


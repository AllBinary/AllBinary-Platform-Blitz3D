; jpackage org.allbinary.game.physics.velocity
; jinterface VelocityInterface extends BasicVelocityInterface
; jabstract VelocityInterface getMaxForwardVelocity_0
; jabstract VelocityInterface getMaxReverseVelocity_0
; jabstract VelocityInterface limitMaxXYForwardVelocity_0
; jabstract VelocityInterface limitMaxXYReverseVelocity_0
; jabstract VelocityInterface limitXYToForwardAndReverseMaxVelocity_0
; jabstract VelocityInterface limitMaxXYVelocity_1
; jabstract VelocityInterface setMaxForwardVelocity_1
; jabstract VelocityInterface setMaxReverseVelocity_1
Global VelocityInterface__sinit% = 0
Function VelocityInterface__clinit%()
    If (VelocityInterface__sinit <> 0) Then
        Return 0
    EndIf
    VelocityInterface__sinit = 1
    Return 0
    Return 0
End Function


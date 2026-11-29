; jpackage org.allbinary.game.collision
; jinterface CollidableInterface extends NamedInterface
; jabstract CollidableInterface isCollidable_1
; jabstract CollidableInterface isCollision_2
; jabstract CollidableInterface collide_2
; jabstract CollidableInterface getCollisionTypeWith_1
Global CollidableInterface__sinit% = 0
Function CollidableInterface__clinit%()
    If (CollidableInterface__sinit <> 0) Then
        Return 0
    EndIf
    CollidableInterface__sinit = 1
    Return 0
    Return 0
End Function


; jpackage org.allbinary.layer
; jinterface LayerInterface extends NamedInterface PaintableInterface GroupInterfaceCompositeInterface PositionInterface
; jabstract LayerInterface getHeight_0
; jabstract LayerInterface getWidth_0
; jabstract LayerInterface getHalfHeight_0
; jabstract LayerInterface getHalfWidth_0
; jabstract LayerInterface getXP_0
; jabstract LayerInterface getYP_0
; jabstract LayerInterface getZP_0
; jabstract LayerInterface getX2_0
; jabstract LayerInterface getY2_0
; jabstract LayerInterface getZ2_0
; jabstract LayerInterface isVisible_0
; jabstract LayerInterface moveDXYZ_3
; jabstract LayerInterface setVisible_1
; jabstract LayerInterface implmentsTickableInterface_0
; jabstract LayerInterface implmentsCollidableInterface_0
; jabstract LayerInterface implmentsGameInputInterface_0
; jabstract LayerInterface implmentsArtificialIntelligenceCompositeInterface_0
; jabstract LayerInterface getType_0
Global LayerInterface__sinit% = 0
Function LayerInterface__clinit%()
    If (LayerInterface__sinit <> 0) Then
        Return 0
    EndIf
    LayerInterface__sinit = 1
    Return 0
    Return 0
End Function


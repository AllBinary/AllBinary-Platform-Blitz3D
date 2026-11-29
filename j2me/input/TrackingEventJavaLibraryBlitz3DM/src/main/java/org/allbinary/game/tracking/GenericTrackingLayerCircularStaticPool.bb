; jpackage org.allbinary.game.tracking
; jclass GenericTrackingLayerCircularStaticPool extends AllBinaryLayerCircularPool
Global GenericTrackingLayerCircularStaticPool__sinit% = 0
Global GenericTrackingLayerCircularStaticPool__sv_SINGLETON% = 0
Function GenericTrackingLayerCircularStaticPool__sget_SINGLETON%()
    GenericTrackingLayerCircularStaticPool__clinit()
    Return GenericTrackingLayerCircularStaticPool__sv_SINGLETON
    Return 0
End Function
Function GenericTrackingLayerCircularStaticPool__sset_SINGLETON%(v%)
    GenericTrackingLayerCircularStaticPool__clinit()
    GenericTrackingLayerCircularStaticPool__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function GenericTrackingLayerCircularStaticPool__clinit%()
    If (GenericTrackingLayerCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    GenericTrackingLayerCircularStaticPool__sinit = 1
    AllBinaryLayerCircularPool__clinit()
    GenericTrackingLayerCircularStaticPool__sv_SINGLETON = GenericTrackingLayerCircularStaticPool__new_0()
    Return 0
    Return 0
End Function
Function GenericTrackingLayerCircularStaticPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericTrackingLayerCircularStaticPool__init_0%(this%)
    AllBinaryLayerCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericTrackingLayerCircularStaticPool__initFields(this)
    Return 0
    Return 0
End Function
Function GenericTrackingLayerCircularStaticPool__new_0%()
    Local this%
    GenericTrackingLayerCircularStaticPool__clinit()
    this = jnew(jcid_GenericTrackingLayerCircularStaticPool, jsize_GenericTrackingLayerCircularStaticPool)
    GenericTrackingLayerCircularStaticPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericTrackingLayerCircularStaticPool__s_getInstance_0%()
    GenericTrackingLayerCircularStaticPool__clinit()
    Return GenericTrackingLayerCircularStaticPool__sget_SINGLETON()
    Return 0
    Return 0
End Function


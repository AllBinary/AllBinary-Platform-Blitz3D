; jpackage org.allbinary.game.tracking
; jclass TrackingEvent extends AllBinaryEventObject
; jfield TrackingEvent layerInterface
Global TrackingEvent__sinit% = 0
Function TrackingEvent__clinit%()
    If (TrackingEvent__sinit <> 0) Then
        Return 0
    EndIf
    TrackingEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function TrackingEvent__initFields%(this%)
    TrackingEvent__uset_layerInterface(this, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrackingEvent__init_1%(this%, p_allBinaryLayerInterface%)
    Local l_allBinaryLayerInterface%
    l_allBinaryLayerInterface = p_allBinaryLayerInterface
    AllBinaryEventObject__init_1(this, l_allBinaryLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackingEvent__initFields(this)
    If (l_allBinaryLayerInterface <> TrackingEventHandler__s_getInstance_0()) Then
        jm_setLayerInterface_1__hO__xAllBinaryLayer(this, l_allBinaryLayerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TrackingEvent__new_1%(p_allBinaryLayerInterface%)
    Local this%
    TrackingEvent__clinit()
    this = jnew(jcid_TrackingEvent, jsize_TrackingEvent)
    TrackingEvent__init_1(this, p_allBinaryLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TrackingEvent__m_init_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_setSource_1__hO__xAny(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrackingEvent__m_getLayerInterface_0%(this%)
    Return TrackingEvent__uget_layerInterface(this)
    Return 0
    Return 0
End Function
Function TrackingEvent__m_setLayerInterface_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    TrackingEvent__uset_layerInterface(this, l_layerInterface)
    Return 0
    Return 0
End Function
Function TrackingEvent__m_setLayerInterfaceForCircularStaticPool_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    TrackingEvent__uset_layerInterface(this, l_layerInterface)
    Return 0
    Return 0
End Function
Function TrackingEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9e5c4b09e76ac7ec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f53fc928687a8a73))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(TrackingEvent__uget_layerInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_9e5c4b09e76ac7ec "TrackingEvent: ~000A"
; jstr jls_f53fc928687a8a73 "LayerInterface: "


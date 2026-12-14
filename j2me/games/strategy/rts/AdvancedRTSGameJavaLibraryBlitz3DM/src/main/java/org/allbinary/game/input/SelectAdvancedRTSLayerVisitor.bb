; jpackage org.allbinary.game.input
; jclass SelectAdvancedRTSLayerVisitor extends Visitor
; jfield SelectAdvancedRTSLayerVisitor selectedRTSLayersPlayerGameInput
Global SelectAdvancedRTSLayerVisitor__sinit% = 0
Function SelectAdvancedRTSLayerVisitor__clinit%()
    If (SelectAdvancedRTSLayerVisitor__sinit <> 0) Then
        Return 0
    EndIf
    SelectAdvancedRTSLayerVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitor__init_1%(this%, p_selectedRTSLayersPlayerGameInput%)
    Local l_selectedRTSLayersPlayerGameInput%
    l_selectedRTSLayersPlayerGameInput = p_selectedRTSLayersPlayerGameInput
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectAdvancedRTSLayerVisitor__initFields(this)
    SelectAdvancedRTSLayerVisitor__uset_selectedRTSLayersPlayerGameInput(this, l_selectedRTSLayersPlayerGameInput)
    Return 0
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitor__new_1%(p_selectedRTSLayersPlayerGameInput%)
    Local this%
    SelectAdvancedRTSLayerVisitor__clinit()
    this = jnew(jcid_SelectAdvancedRTSLayerVisitor, jsize_SelectAdvancedRTSLayerVisitor)
    SelectAdvancedRTSLayerVisitor__init_1(this, p_selectedRTSLayersPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectAdvancedRTSLayerVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_selectedLayer%, jt_0%, l_rtsGameLayer%, l_assignWaypointsUtil%, l_list%
    Local l_currentRTSLayer%, l_unitLayer%, l_index%, jfirst_N78937%
    l_anyType = p_anyType
    l_selectedLayer = l_anyType
    jt_0 = (l_selectedLayer <> CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If jt_0 Then
        jt_0 = (jm_getType_0(l_selectedLayer) = BuildingLayer__s_getStaticType_0())
    EndIf
    If jt_0 Then
        l_rtsGameLayer = l_selectedLayer
        l_assignWaypointsUtil = AssignWaypointsUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_list = jm_getSelectedBasicArrayList_0(SelectAdvancedRTSLayerVisitor__uget_selectedRTSLayersPlayerGameInput(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_currentRTSLayer = 0
        l_unitLayer = 0
        l_index = (jm_size_0(l_list) - 1)
        jfirst_N78937 = 1
        Repeat
            If (Not jfirst_N78937) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N78937 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_currentRTSLayer = jm_get_1__hI(l_list, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getType_0(l_currentRTSLayer) = UnitLayer__s_getStaticType_0()) Then
                l_unitLayer = l_currentRTSLayer
                jm_setParentLayer_1__hO__xAdvancedRTSGameLayer(l_unitLayer, l_rtsGameLayer)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_set_2__hOO__xUnitLayer_AdvancedRTSGameLayer(l_assignWaypointsUtil, l_unitLayer, l_rtsGameLayer)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function


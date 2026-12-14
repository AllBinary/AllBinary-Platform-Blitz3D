; jpackage org.allbinary.game.layer.identification
; jclass GroupLayerManagerListener extends LayerManagerEventListener
; jfield GroupLayerManagerListener logUtil list
Global GroupLayerManagerListener__sinit% = 0
Global GroupLayerManagerListener__sv_SINGLETON% = 0
Function GroupLayerManagerListener__sget_SINGLETON%()
    GroupLayerManagerListener__clinit()
    Return GroupLayerManagerListener__sv_SINGLETON
    Return 0
End Function
Function GroupLayerManagerListener__sset_SINGLETON%(v%)
    GroupLayerManagerListener__clinit()
    GroupLayerManagerListener__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function GroupLayerManagerListener__clinit%()
    If (GroupLayerManagerListener__sinit <> 0) Then
        Return 0
    EndIf
    GroupLayerManagerListener__sinit = 1
    LayerManagerEventListener__clinit()
    GroupLayerManagerListener__sv_SINGLETON = GroupLayerManagerListener__new_0()
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__initFields%(this%)
    GroupLayerManagerListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupLayerManagerListener__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__s_getInstance_0%()
    GroupLayerManagerListener__clinit()
    Return GroupLayerManagerListener__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__init_0%(this%)
    LayerManagerEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupLayerManagerListener__initFields(this)
    jm_addListener_1__hO(LayerManagerEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__new_0%()
    Local this%
    GroupLayerManagerListener__clinit()
    this = jnew(jcid_GroupLayerManagerListener, jsize_GroupLayerManagerListener)
    GroupLayerManagerListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GroupLayerManagerListener__m_clear_0%(this%)
    Local l_groupList%, l_size%, l_index%, jfirst_N72567%
    l_groupList = 0
    l_size = jm_size_0(GroupLayerManagerListener__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N72567 = 1
    Repeat
        If (Not jfirst_N72567) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N72567 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_groupList = jr_aget(jgetf_objectArray(GroupLayerManagerListener__uget_list(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(l_groupList)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_getGroupSizeFromInterface_1__pO%(this%, p_groupInterfaceCompositeInterface%)
    Local l_groupInterfaceCompositeInterface%, l_groupInterfaceArray%
    l_groupInterfaceCompositeInterface = p_groupInterfaceCompositeInterface
    l_groupInterfaceArray = jm_getGroupInterface_0(l_groupInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getGroupSize_1__hO(this, jr_aget(l_groupInterfaceArray, 0))
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_getGroupSize_1__pO%(this%, p_groupInterface%)
    Local l_groupInterface%, l_id%
    l_groupInterface = p_groupInterface
    l_id = jm_getGroupId_0(l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getGroupSizeById_1__hI(this, l_id)
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_getList_1__pO%(this%, p_groupInterface%)
    Local l_groupInterface%, l_id%
    l_groupInterface = p_groupInterface
    l_id = jm_getGroupId_0(l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getListById_1__hI(this, l_id)
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_getListById_1__pI%(this%, p_groupId%)
    Local l_groupId%, l_groupList%
    l_groupId = p_groupId
    l_groupList = jr_aget(jgetf_objectArray(GroupLayerManagerListener__uget_list(this)), l_groupId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_groupList
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_getGroupSizeById_1__pI%(this%, p_groupId%)
    Local l_groupId%, l_groupList%, l_size%
    l_groupId = p_groupId
    l_groupList = jr_aget(jgetf_objectArray(GroupLayerManagerListener__uget_list(this)), l_groupId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_groupList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_size
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_areAllOtherGroupsEmpty_1__pO%(this%, p_groupInterface%)
    Local l_groupInterface%, l_id%, l_size%, l_index%, jfirst_N73600%, l_groupSize%
    l_groupInterface = p_groupInterface
    l_id = jm_getGroupId_0(l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(GroupLayerManagerListener__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N73600 = 1
    Repeat
        If (Not jfirst_N73600) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N73600 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (l_id <> l_index) Then
            l_groupSize = jm_getGroupSizeById_1__hI(this, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_groupSize <> 0) Then
                jm_putF_3__hSOS(GroupLayerManagerListener__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_a694bc040257f834)), l_groupSize)), this, jr_str(jls_8f1b54f038a1f639))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return 0
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_isIdInList_2__pIO%(this%, p_id%, p_excludeGroupList%)
    Local l_id%, l_excludeGroupList%, l_size%, l_groupInterfaceArray%, l_groupInterface%, l_groupId%
    Local l_index%, jfirst_N74072%, l_size2%, l_index2%, jfirst_N74188%
    l_id = p_id
    l_excludeGroupList = p_excludeGroupList
    l_size = jm_size_0(l_excludeGroupList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_groupInterfaceArray = 0
    l_groupInterface = 0
    l_groupId = 0
    l_index = (l_size - 1)
    jfirst_N74072 = 1
    Repeat
        If (Not jfirst_N74072) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N74072 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_groupInterfaceArray = jr_aget(jgetf_objectArray(l_excludeGroupList), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size2 = jr_alen(l_groupInterfaceArray)
        l_index2 = 0
        jfirst_N74188 = 1
        Repeat
            If (Not jfirst_N74188) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N74188 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            l_groupInterface = jr_aget(l_groupInterfaceArray, l_index2)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_groupId = jm_getGroupId_0(l_groupInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_groupId = l_id) Then
                Return 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_areAllOtherGroupsLessThan_2__pOI%(this%, p_excludeGroupList%, p_maxSize%)
    Local l_excludeGroupList%, l_maxSize%, l_size%, l_index%, jfirst_N74589%, l_groupSize%
    l_excludeGroupList = p_excludeGroupList
    l_maxSize = p_maxSize
    l_size = jm_size_0(GroupLayerManagerListener__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N74589 = 1
    Repeat
        If (Not jfirst_N74589) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N74589 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (jm_isIdInList_2__hIO__xint_BasicArrayList(this, l_index, l_excludeGroupList) = 0) Then
            l_groupSize = jm_getGroupSizeById_1__hI(this, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_groupSize >= l_maxSize) Then
                Return 0
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_init_1__pI%(this%, p_total%)
    Local l_total%
    l_total = p_total
    While (jm_size_0(GroupLayerManagerListener__uget_list(this)) <= (l_total + 1))
        jm_add_1__hO__xBasicArrayListD(GroupLayerManagerListener__uget_list(this), BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_onCreateLayerManagerEvent_1__pO%(this%, p_layerManagerEvent%)
    Local l_layerManagerEvent%, l_layerInterface%, l_groupInterfaceArray%, l_size%, l_id%, l_groupList%
    Local l_index%, jfirst_N75341%
    l_layerManagerEvent = p_layerManagerEvent
    l_layerInterface = jm_getLayerInterface_0(l_layerManagerEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_groupInterfaceArray = jm_getGroupInterface_0(l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_groupInterfaceArray)
    l_id = 0
    l_groupList = 0
    l_index = 0
    jfirst_N75341 = 1
    Repeat
        If (Not jfirst_N75341) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75341 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_id = jm_getGroupId_0(jr_aget(l_groupInterfaceArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_groupList = jr_aget(jgetf_objectArray(GroupLayerManagerListener__uget_list(this)), l_id)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_groupList = 0) Then
            jm_putF_3__hSOS(GroupLayerManagerListener__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_60789546da179a1c)), l_id)), this, jr_str(jls_fc8bd094d830fcf0))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hO__xAllBinaryLayer(l_groupList, l_layerInterface) = 0) Then
            jm_add_1__hO__xAllBinaryLayer(l_groupList, l_layerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_onDeleteLayerManagerEvent_1__pO%(this%, p_layerManagerEvent%)
    Local l_layerManagerEvent%, l_layerInterface%, l_groupInterfaceArray%, l_size%, l_id%, l_groupList%
    Local l_index%, jfirst_N76006%
    l_layerManagerEvent = p_layerManagerEvent
    l_layerInterface = jm_getLayerInterface_0(l_layerManagerEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_groupInterfaceArray = jm_getGroupInterface_0(l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_groupInterfaceArray)
    l_id = 0
    l_groupList = 0
    l_index = 0
    jfirst_N76006 = 1
    Repeat
        If (Not jfirst_N76006) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76006 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_id = jm_getGroupId_0(jr_aget(l_groupInterfaceArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_groupList = jr_aget(jgetf_objectArray(GroupLayerManagerListener__uget_list(this)), l_id)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hO__xAllBinaryLayer(l_groupList, l_layerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupLayerManagerListener__m_log_0%(this%)
    Local l_stringBuffer%, l_GROUP%, l_SPACE%, l_TOTAL_LABEL%, l_size%, l_index%, jfirst_N76544%
    Local l_groupList%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_GROUP = jr_str(jls_84e6c03b73e1be98)
    l_SPACE = jgetf_SPACE(CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_TOTAL_LABEL = jgetf_TOTAL_LABEL(CommonLabels__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(GroupLayerManagerListener__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N76544 = 1
    Repeat
        If (Not jfirst_N76544) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N76544 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_groupList = jr_aget(jgetf_objectArray(GroupLayerManagerListener__uget_list(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_GROUP)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_SPACE)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_TOTAL_LABEL)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_groupList))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_SPACE)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GroupLayerManagerListener__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_60789546da179a1c "id: "
; jstr jls_84e6c03b73e1be98 "Group: "
; jstr jls_8f1b54f038a1f639 "areAllOtherGroupsEmpty"
; jstr jls_a694bc040257f834 "Group Size: "
; jstr jls_dc1d71bbb5c4d2a5 "log"
; jstr jls_fc8bd094d830fcf0 "onCreateLayerManagerEvent"


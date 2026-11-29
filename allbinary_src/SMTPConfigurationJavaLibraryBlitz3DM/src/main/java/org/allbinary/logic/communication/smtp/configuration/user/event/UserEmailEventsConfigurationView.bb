; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventsConfigurationView extends Object implements DomNodeInterface
; jfield UserEmailEventsConfigurationView logUtil commonStrings userEmailEventsConfigurationInterface
Global UserEmailEventsConfigurationView__sinit% = 0
Function UserEmailEventsConfigurationView__clinit%()
    If (UserEmailEventsConfigurationView__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationView__initFields%(this%)
    UserEmailEventsConfigurationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationView__init_1%(this%, p_node%)
    Local l_node%, l_childNodeList%, l_emailEventConfigurationNodeVector%, l_size%, l_index%
    Local jfirst_N69887%, l_userEmailConfigurationNode%, l_userEmailEventConfigurationView%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationView__initFields(this)
    UserEmailEventsConfigurationView__uset_userEmailEventsConfigurationInterface(this, UserEmailEventsConfiguration__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_childNodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailEventConfigurationNodeVector = DomSearchHelper__s_getAllNodesNoThrow_2__hSO(UserEmailEventConfigurationData__sget_NAME(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_emailEventConfigurationNodeVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69887 = 1
    Repeat
        If (Not jfirst_N69887) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69887 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_userEmailConfigurationNode = jm_get_1__hI(l_emailEventConfigurationNodeVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userEmailEventConfigurationView = UserEmailEventConfigurationView__new_1(l_userEmailConfigurationNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addUserEmailEventConfiguration_1__hU(UserEmailEventsConfigurationView__uget_userEmailEventsConfigurationInterface(this), jm_getUserEmailEventConfigurationInterface_0(l_userEmailEventConfigurationView))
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
Function UserEmailEventsConfigurationView__new_1%(p_node%)
    Local this%
    UserEmailEventsConfigurationView__clinit()
    this = jnew(jcid_UserEmailEventsConfigurationView, jsize_UserEmailEventsConfigurationView)
    UserEmailEventsConfigurationView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventsConfigurationView__init_b_1%(this%, p_userEmailEventsConfigurationInterface%)
    Local l_userEmailEventsConfigurationInterface%
    l_userEmailEventsConfigurationInterface = p_userEmailEventsConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationView__initFields(this)
    UserEmailEventsConfigurationView__uset_userEmailEventsConfigurationInterface(this, l_userEmailEventsConfigurationInterface)
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationView__new_b_1%(p_userEmailEventsConfigurationInterface%)
    Local this%
    UserEmailEventsConfigurationView__clinit()
    this = jnew(jcid_UserEmailEventsConfigurationView, jsize_UserEmailEventsConfigurationView)
    UserEmailEventsConfigurationView__init_b_1(this, p_userEmailEventsConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventsConfigurationView__m_getUserEmailEventsConfigurationInterface_0%(this%)
    Return UserEmailEventsConfigurationView__uget_userEmailEventsConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_userEmailConfigurationMapping%, l_node%, l_emailEventHashMap%, l_set%
    Local l_eventNameArray%, l_size%, l_index%, jfirst_N70731%, l_eventName%, l_userEmailEventsConfigurationInterface%
    Local l_userEmailEventConfigurationView%
    l_document = p_document
    l_userEmailConfigurationMapping = UserEmailEventsConfigurationMapping__new_1(UserEmailEventsConfigurationView__uget_userEmailEventsConfigurationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_createElement_1__hS(l_document, UserEmailEventsConfigurationData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailEventHashMap = jm_getEventConfigurationHashMap_0(jm_getUserEmailEventsConfigurationInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(l_emailEventHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailEventsConfigurationView__uget_logUtil(this), jr_concat(jr_str(jls_47f2957b87076a87), jr_strOfLong(jm_size_0(l_set))), this, jgetf_CONSTRUCTOR(UserEmailEventsConfigurationView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_eventNameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_eventNameArray)
    l_index = 0
    jfirst_N70731 = 1
    Repeat
        If (Not jfirst_N70731) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70731 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_eventName = jr_aget(l_eventNameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userEmailEventsConfigurationInterface = jm_get_1__hS(l_emailEventHashMap, l_eventName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userEmailEventConfigurationView = UserEmailEventConfigurationView__new_1(l_userEmailEventsConfigurationInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_userEmailEventConfigurationView, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_47f2957b87076a87 "Number Of Email Events Specified in file: "


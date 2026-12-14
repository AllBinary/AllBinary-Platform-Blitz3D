; jpackage org.allbinary.graphics.form.item
; jclass CommandTextItemArrayFactory extends Object
; jfield CommandTextItemArrayFactory list visitorInterface
Global CommandTextItemArrayFactory__sinit% = 0
Function CommandTextItemArrayFactory__clinit%()
    If (CommandTextItemArrayFactory__sinit <> 0) Then
        Return 0
    EndIf
    CommandTextItemArrayFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CommandTextItemArrayFactory__initFields%(this%)
    CommandTextItemArrayFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandTextItemArrayFactory__init_1%(this%, p_visitorInterface%)
    Local l_visitorInterface%
    l_visitorInterface = p_visitorInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandTextItemArrayFactory__initFields(this)
    CommandTextItemArrayFactory__uset_visitorInterface(this, l_visitorInterface)
    Return 0
    Return 0
End Function
Function CommandTextItemArrayFactory__new_1%(p_visitorInterface%)
    Local this%
    CommandTextItemArrayFactory__clinit()
    this = jnew(jcid_CommandTextItemArrayFactory, jsize_CommandTextItemArrayFactory)
    CommandTextItemArrayFactory__init_1(this, p_visitorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandTextItemArrayFactory__m_getInstance_3__pOOO%(this%, p_vector%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_vector%, l_backgroundBasicColor%, l_foregroundBasicColor%, l_vectorUtil%, l_size%
    Local l_textItem%, l_priorityLimit%, l_displayInfo%, jt_0%, jt_1%, jt_2%, l_isLargeEnoughDisplayForBigMenu%
    Local l_command%, l_index%, jfirst_N73899%, l_aBoolean%, l_textItemArray%, l_size2%, jfirst_N74434%
    l_vector = p_vector
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    l_vectorUtil = VectorUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_getSize_1__hO__xAny(l_vectorUtil, l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(CommandTextItemArrayFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_textItem = 0
    l_priorityLimit = 7
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isPortrait_0(l_displayInfo) <> 0)
    If jt_0 Then
        jt_0 = (jm_getLastHeight_0(l_displayInfo) >= jgetf_MEDIUM_WIDTH(ScreenInfo__s_getInstance_0()))
    EndIf
    jt_2 = (jt_0)
    If Not jt_2 Then
        jt_1 = (jm_isPortrait_0(l_displayInfo) = 0)
        If jt_1 Then
            jt_1 = (jm_getLastWidth_0(l_displayInfo) >= jgetf_MEDIUM_WIDTH(ScreenInfo__s_getInstance_0()))
        EndIf
        jt_2 = (jt_1)
    EndIf
    l_isLargeEnoughDisplayForBigMenu = jt_2
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_isLargeEnoughDisplayForBigMenu = 0) And (l_size > 3)) Then
        l_priorityLimit = 3
    EndIf
    l_command = 0
    l_index = 0
    jfirst_N73899 = 1
    Repeat
        If (Not jfirst_N73899) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73899 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_command = jm_elementAt_2__hOI__xAny_int(l_vectorUtil, l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getPriority_0(l_command) < l_priorityLimit) Then
            l_aBoolean = jm_visit_1__hO__xCommand(CommandTextItemArrayFactory__uget_visitorInterface(this), l_command)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_booleanValue_0(l_aBoolean) <> 0) Then
                l_textItem = CommandTextItem__new_5(l_command, LcduiImageItem__sget_LAYOUT_DEFAULT(), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), l_backgroundBasicColor, l_foregroundBasicColor)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hO__xCommandTextItem(CommandTextItemArrayFactory__uget_list(this), l_textItem)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_textItemArray = jr_newArray(jm_size_0(CommandTextItemArrayFactory__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jr_alen(l_textItemArray)
    l_index = 0
    jfirst_N74434 = 1
    Repeat
        If (Not jfirst_N74434) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74434 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        jr_aset(l_textItemArray, l_index, jr_aget(jgetf_objectArray(CommandTextItemArrayFactory__uget_list(this)), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_textItemArray
    Return 0
    Return 0
End Function


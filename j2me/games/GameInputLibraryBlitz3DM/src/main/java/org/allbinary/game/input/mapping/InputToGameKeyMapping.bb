; jpackage org.allbinary.game.input.mapping
; jclass InputToGameKeyMapping extends InputMapping
; jfield InputToGameKeyMapping gameKeyFactory mappedGameKeys platformToGameKeyMapping negativePlatformToGameKeyMapping
Global InputToGameKeyMapping__sinit% = 0
Global InputToGameKeyMapping__sv_instance% = 0
Function InputToGameKeyMapping__sget_instance%()
    InputToGameKeyMapping__clinit()
    Return InputToGameKeyMapping__sv_instance
    Return 0
End Function
Function InputToGameKeyMapping__sset_instance%(v%)
    InputToGameKeyMapping__clinit()
    InputToGameKeyMapping__sv_instance = v
    Return v
    Return 0
End Function
Function InputToGameKeyMapping__clinit%()
    If (InputToGameKeyMapping__sinit <> 0) Then
        Return 0
    EndIf
    InputToGameKeyMapping__sinit = 1
    InputMapping__clinit()
    InputToGameKeyMapping__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__initFields%(this%)
    Local jt_0%, jt_1%
    InputToGameKeyMapping__uset_gameKeyFactory(this, GameKeyFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(4)
    jr_aput(jt_0, 0, jgetf_UP(InputToGameKeyMapping__uget_gameKeyFactory(this)))
    jr_aput(jt_0, 1, jgetf_DOWN(InputToGameKeyMapping__uget_gameKeyFactory(this)))
    jr_aput(jt_0, 2, jgetf_LEFT(InputToGameKeyMapping__uget_gameKeyFactory(this)))
    jr_aput(jt_0, 3, jgetf_RIGHT(InputToGameKeyMapping__uget_gameKeyFactory(this)))
    InputToGameKeyMapping__uset_mappedGameKeys(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputToGameKeyMapping__uset_platformToGameKeyMapping(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputToGameKeyMapping__uset_negativePlatformToGameKeyMapping(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__s_getNullInstance_0%()
    InputToGameKeyMapping__clinit()
    If (InputToGameKeyMapping__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        InputToGameKeyMapping__sset_instance(InputToGameKeyMapping__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return InputToGameKeyMapping__sget_instance()
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__init_0%(this%)
    InputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputToGameKeyMapping__initFields(this)
    jm_putF_3__hSOS(InputToGameKeyMapping__uget_logUtil(this), jgetf_START(InputToGameKeyMapping__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(InputToGameKeyMapping__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__new_0%()
    Local this%
    InputToGameKeyMapping__clinit()
    this = jnew(jcid_InputToGameKeyMapping, jsize_InputToGameKeyMapping)
    InputToGameKeyMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputToGameKeyMapping__m_clear_0%(this%)
    Local l_index%, jfirst_N75587%
    l_index = (jr_alen(InputToGameKeyMapping__uget_platformToGameKeyMapping(this)) - 1)
    jfirst_N75587 = 1
    Repeat
        If (Not jfirst_N75587) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N75587 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(InputToGameKeyMapping__uget_platformToGameKeyMapping(this), l_index, jgetf_NONE(InputToGameKeyMapping__uget_gameKeyFactory(this)))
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
Function InputToGameKeyMapping__m_removeAll_0%(this%)
    InputMapping__m_removeAll_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_addMapping_1__pO%(this%, p_inputToGameKeyMapping%)
    Local l_inputToGameKeyMapping%, l_index%, jfirst_N75823%, l_input%
    l_inputToGameKeyMapping = p_inputToGameKeyMapping
    l_index = (jm_getMaxMappable_0(l_inputToGameKeyMapping) - 1)
    jfirst_N75823 = 1
    Repeat
        If (Not jfirst_N75823) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N75823 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_input = jm_getInstance_1__hI(l_inputToGameKeyMapping, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_input <> jgetf_NONE(InputToGameKeyMapping__uget_gameKeyFactory(this))) Then
            jm_addAll_2__hOU(this, l_input, jm_getMappedInput_1__hO__xInput(l_inputToGameKeyMapping, l_input))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_addAll_2__pOO%(this%, p_input%, p_list%)
    Local l_input%, l_list%, l_index%, jfirst_N76142%, l_mappedToInput%
    l_input = p_input
    l_list = p_list
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N76142 = 1
    Repeat
        If (Not jfirst_N76142) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N76142 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_mappedToInput = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_2__hOO__xInput_Input(this, l_input, l_mappedToInput)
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
Function InputToGameKeyMapping__m_add_2__pOO%(this%, p_input%, p_mappedToInput%)
    Local l_input%, l_mappedToInput%
    l_input = p_input
    l_mappedToInput = p_mappedToInput
    InputMapping__m_add_2__hOO__xInput_Input(this, l_input, l_mappedToInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_2__hOO__xInput_Input(this, l_input, l_mappedToInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_remove_2__pOO%(this%, p_input%, p_mappedToInput%)
    Local l_input%, l_mappedToInput%
    l_input = p_input
    l_mappedToInput = p_mappedToInput
    jm_putF_3__hSOS(InputToGameKeyMapping__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_toString_1__hO__xInput(StringUtil__s_getInstance_0(), l_input)), jr_str(jls_00a00d4ea91014b6)), jm_toString_1__hO__xInput(StringUtil__s_getInstance_0(), l_mappedToInput))), this, jr_str(jls_4afe12947cc89cdc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMapping__m_remove_2__hOO__xInput_Input(this, l_input, l_mappedToInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_2__hOU(this, l_input, jgetf_NONE(InputToGameKeyMapping__uget_gameKeyFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_set_2__pOO%(this%, p_input%, p_mappedToInput%)
    Local l_input%, l_mappedToInput%, l_id%, jt_0%
    l_input = p_input
    l_mappedToInput = p_mappedToInput
    l_id = jm_getId_0(l_mappedToInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_id >= 0)
    If jt_0 Then
        jt_0 = (l_id < jr_alen(InputToGameKeyMapping__uget_platformToGameKeyMapping(this)))
    EndIf
    If jt_0 Then
        jr_aset(InputToGameKeyMapping__uget_platformToGameKeyMapping(this), l_id, l_input)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_getMaxMappable_0%(this%)
    Return jr_alen(InputToGameKeyMapping__uget_platformToGameKeyMapping(this))
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_getReverseInstance_1__pI%(this%, p_id%)
    Local l_id%, l_list%, l_inputFactory%, l_index%, jfirst_N77256%, l_input%
    l_id = p_id
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputFactory = InputFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77256 = 1
    Repeat
        If (Not jfirst_N77256) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77256 = 0
        If (Not (l_index < jr_alen(InputToGameKeyMapping__uget_platformToGameKeyMapping(this)))) Then
            Exit
        EndIf
        If (jm_getId_0(jr_aget(InputToGameKeyMapping__uget_platformToGameKeyMapping(this), l_index)) = l_id) Then
            l_input = jm_getInstanceById_1__hI(l_inputFactory, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_input <> 0) Then
                jm_add_1__hO__xInput(l_list, l_input)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_list
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_initGameKey_2__pOO%(this%, p_canvas%, p_gameKey%)
    Local l_canvas%, l_gameKey%, l_key%, jt_0%
    l_canvas = p_canvas
    l_gameKey = p_gameKey
    l_key = jm_getKeyCode_1__hI(l_canvas, jm_getId_0(l_gameKey))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_key < 0)
    If jt_0 Then
        jt_0 = ((0 - l_key) < jr_alen(InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping(this)))
    EndIf
    If jt_0 Then
        jr_aset(InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping(this), (0 - l_key), l_gameKey)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_key > 0) Then
        If (jr_aget(InputToGameKeyMapping__uget_platformToGameKeyMapping(this), l_key) = jgetf_NONE(InputToGameKeyMapping__uget_gameKeyFactory(this))) Then
            jr_aset(InputToGameKeyMapping__uget_platformToGameKeyMapping(this), l_key, l_gameKey)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        PreLogUtil__s_putOE_4__hSOSO(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_toString_0(l_gameKey)), jgetf_COLON_SEP(CommonSeps__s_getInstance_0())), l_key)), this, jgetf_INIT(InputToGameKeyMapping__uget_commonStrings(this)), Exception__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_getSmallestCanvasGameKeyCode_1__pO%(this%, p_canvas%)
    Local l_canvas%, l_nextKey%, l_smallestKey%, l_index%, jfirst_N78165%
    l_canvas = p_canvas
    l_nextKey = 0
    l_smallestKey = 0
    l_index = jr_alen(InputToGameKeyMapping__uget_mappedGameKeys(this))
    jfirst_N78165 = 1
    Repeat
        jfirst_N78165 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_nextKey = jm_getKeyCode_1__hI(l_canvas, jm_getId_0(jr_aget(InputToGameKeyMapping__uget_mappedGameKeys(this), l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_nextKey < l_smallestKey) Then
            l_smallestKey = l_nextKey
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_smallestKey
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_init_1__pO%(this%, p_canvas%)
    Local l_canvas%, l_negativePlatformToGameKeyMapping%, l_smallestKey%, l_index%, jfirst_N78690%
    Local jfirst_N78840%, jt_0%, l_t%
    l_canvas = p_canvas
    Repeat
        l_negativePlatformToGameKeyMapping = jr_newArray(0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_smallestKey = jm_getSmallestCanvasGameKeyCode_1__hO__xCanvas(this, l_canvas)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_smallestKey < 0) Then
            l_smallestKey = (l_smallestKey - 1)
            If (l_smallestKey < ($FFFFFF00)) Then
                l_smallestKey = ($FFFFFF00)
            EndIf
            l_negativePlatformToGameKeyMapping = jr_newArray((0 - l_smallestKey))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = jr_alen(l_negativePlatformToGameKeyMapping)
            jfirst_N78690 = 1
            Repeat
                jfirst_N78690 = 0
                l_index = l_index - 1
                If (Not (l_index >= 0)) Then
                    Exit
                EndIf
                jr_aset(l_negativePlatformToGameKeyMapping, l_index, jgetf_NONE(InputToGameKeyMapping__uget_gameKeyFactory(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            InputToGameKeyMapping__uset_negativePlatformToGameKeyMapping(this, l_negativePlatformToGameKeyMapping)
        EndIf
        l_index = jr_alen(InputToGameKeyMapping__uget_mappedGameKeys(this))
        jfirst_N78840 = 1
        Repeat
            jfirst_N78840 = 0
            l_index = l_index - 1
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            jm_initGameKey_2__hOO(this, l_canvas, jr_aget(InputToGameKeyMapping__uget_mappedGameKeys(this), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Throwable))
    EndIf
    If jt_0 Then
        l_t = jexc
        jexc = 0
        jm_put_4__hSOSU(InputToGameKeyMapping__uget_logUtil(this), jgetf_EXCEPTION(InputToGameKeyMapping__uget_commonStrings(this)), this, jgetf_INIT(InputToGameKeyMapping__uget_commonStrings(this)), l_t)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_getInstanceForCanvas_2__pOI%(this%, p_canvas%, p_id%)
    Local l_canvas%, l_id%, jt_0%, jt_1%
    l_canvas = p_canvas
    l_id = p_id
    jt_0 = (l_id >= 0)
    If jt_0 Then
        jt_0 = (l_id < jr_alen(InputToGameKeyMapping__uget_platformToGameKeyMapping(this)))
    EndIf
    If jt_0 Then
        Return jr_aget(InputToGameKeyMapping__uget_platformToGameKeyMapping(this), l_id)
    Else
        jt_1 = (l_id < 0)
        If jt_1 Then
            jt_1 = ((0 - l_id) < jr_alen(InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping(this)))
        EndIf
        If jt_1 Then
            Return jr_aget(InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping(this), (0 - l_id))
        Else
            Return jgetf_NONE(InputToGameKeyMapping__uget_gameKeyFactory(this))
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputToGameKeyMapping__m_getInstance_1__pI%(this%, p_id%)
    Local l_id%, jt_0%, jt_1%
    l_id = p_id
    jt_0 = (l_id >= 0)
    If jt_0 Then
        jt_0 = (l_id < jr_alen(InputToGameKeyMapping__uget_platformToGameKeyMapping(this)))
    EndIf
    If jt_0 Then
        Return jr_aget(InputToGameKeyMapping__uget_platformToGameKeyMapping(this), l_id)
    Else
        jt_1 = (l_id < 0)
        If jt_1 Then
            jt_1 = ((0 - l_id) < jr_alen(InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping(this)))
        EndIf
        If jt_1 Then
            Return jr_aget(InputToGameKeyMapping__uget_negativePlatformToGameKeyMapping(this), (0 - l_id))
        Else
            Return jgetf_NONE(InputToGameKeyMapping__uget_gameKeyFactory(this))
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_00a00d4ea91014b6 " == "
; jstr jls_4afe12947cc89cdc "InputToGameKeyMapping::remove"


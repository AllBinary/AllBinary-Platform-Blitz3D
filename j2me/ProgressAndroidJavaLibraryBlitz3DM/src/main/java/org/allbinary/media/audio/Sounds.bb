; jpackage org.allbinary.media.audio
; jclass Sounds extends Object
; jfield Sounds logUtil commonStrings soundStrings soundsFactoryInterface
Global Sounds__sinit% = 0
Function Sounds__clinit%()
    If (Sounds__sinit <> 0) Then
        Return 0
    EndIf
    Sounds__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Sounds__initFields%(this%)
    Sounds__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Sounds__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Sounds__uset_soundStrings(this, SoundStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Sounds__init_1%(this%, p_soundsFactoryInterface%)
    Local l_soundsFactoryInterface%
    l_soundsFactoryInterface = p_soundsFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Sounds__initFields(this)
    Sounds__uset_soundsFactoryInterface(this, l_soundsFactoryInterface)
    Return 0
    Return 0
End Function
Function Sounds__new_1%(p_soundsFactoryInterface%)
    Local this%
    Sounds__clinit()
    this = jnew(jcid_Sounds, jsize_Sounds)
    Sounds__init_1(this, p_soundsFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Sounds__m_init_0%(this%)
    Local l_commonLabels%, l_progressCanvas%, l_soundInterfaceArray%, l_smallIntegerSingletonFactory%
    Local l_indexInteger%, l_indexString%, l_stringBuffer%, l_i%, jfirst_N82500%, l_soundInterfaceCanBeNull%
    jm_putF_3__hSOS(Sounds__uget_logUtil(this), jgetf_START(Sounds__uget_commonStrings(this)), this, jgetf_INIT(Sounds__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(Sounds__uget_soundsFactoryInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_soundInterfaceArray = jm_getSoundInterfaceArray_0(Sounds__uget_soundsFactoryInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_indexInteger = 0
    l_indexString = 0
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N82500 = 1
    Repeat
        If (Not jfirst_N82500) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N82500 = 0
        If (Not (l_i < jr_alen(l_soundInterfaceArray))) Then
            Exit
        EndIf
        l_soundInterfaceCanBeNull = jr_aget(l_soundInterfaceArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_soundInterfaceCanBeNull <> 0) Then
            l_indexInteger = jm_getAt_1__hI(l_smallIntegerSingletonFactory, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_indexString = jm_toString_0(l_indexInteger)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_INDEX_LABEL(l_commonLabels))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_indexString)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SOUND(Sounds__uget_soundStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_classNameOf(l_soundInterfaceCanBeNull))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(Sounds__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_INIT(Sounds__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_init_0(l_soundInterfaceCanBeNull)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addNormalPortion_2__hIS(l_progressCanvas, 100, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_INIT_SOUND(Sounds__uget_soundStrings(this))), l_indexString)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInitialized_1__hZ(Sounds__uget_soundsFactoryInterface(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Sounds__uget_logUtil(this), jgetf_END(Sounds__uget_commonStrings(this)), this, jgetf_INIT(Sounds__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Sounds__m_stopAll_0%(this%)
    Local l_soundInterfaceArray%, l_progressCanvas%, l_player%, l_index%, jfirst_N83450%
    jm_putF_3__hSOS(Sounds__uget_logUtil(this), jgetf_START(Sounds__uget_commonStrings(this)), this, jgetf_STOP_ALL(Sounds__uget_soundStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_soundInterfaceArray = jm_getSoundInterfaceArray_0(Sounds__uget_soundsFactoryInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_player = 0
    l_index = 0
    jfirst_N83450 = 1
    Repeat
        If (Not jfirst_N83450) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N83450 = 0
        If (Not (l_index < jr_alen(l_soundInterfaceArray))) Then
            Exit
        EndIf
        If (jr_aget(l_soundInterfaceArray, l_index) <> 0) Then
            l_player = jm_getPlayerP_0(jr_aget(l_soundInterfaceArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_player <> 0) Then
                jm_stop_0(l_player)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addPortion_3__hISI(l_progressCanvas, 100, jgetf_STOPPING_SOUND(Sounds__uget_soundStrings(this)), l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Sounds__m_closeAll_0%(this%)
    Local l_soundInterfaceArray%, l_progressCanvas%, l_player%, l_index%, jfirst_N83955%
    jm_putF_3__hSOS(Sounds__uget_logUtil(this), jgetf_START(Sounds__uget_commonStrings(this)), this, jgetf_CLOSE_ALL(Sounds__uget_soundStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_soundInterfaceArray = jm_getSoundInterfaceArray_0(Sounds__uget_soundsFactoryInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_player = 0
    l_index = 0
    jfirst_N83955 = 1
    Repeat
        If (Not jfirst_N83955) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N83955 = 0
        If (Not (l_index < jr_alen(l_soundInterfaceArray))) Then
            Exit
        EndIf
        If (jr_aget(l_soundInterfaceArray, l_index) <> 0) Then
            l_player = jm_getPlayerP_0(jr_aget(l_soundInterfaceArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_player <> 0) Then
                jm_close_0(l_player)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addPortion_3__hISI(l_progressCanvas, 100, jgetf_CLOSING_SOUND(Sounds__uget_soundStrings(this)), l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function


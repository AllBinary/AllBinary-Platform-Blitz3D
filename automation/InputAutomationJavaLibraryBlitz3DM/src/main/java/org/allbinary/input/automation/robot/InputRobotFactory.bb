; jpackage org.allbinary.input.automation.robot
; jclass InputRobotFactory extends Object
; jfield InputRobotFactory logUtil commonStrings hashtable helpSetListenerInterface
Global InputRobotFactory__sinit% = 0
Global InputRobotFactory__sv_inputRobotFactory% = 0
Function InputRobotFactory__sget_inputRobotFactory%()
    InputRobotFactory__clinit()
    Return InputRobotFactory__sv_inputRobotFactory
    Return 0
End Function
Function InputRobotFactory__sset_inputRobotFactory%(v%)
    InputRobotFactory__clinit()
    InputRobotFactory__sv_inputRobotFactory = v
    Return v
    Return 0
End Function
Function InputRobotFactory__clinit%()
    If (InputRobotFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputRobotFactory__sinit = 1
    Object__clinit()
    InputRobotFactory__sv_inputRobotFactory = InputRobotFactory__new_0()
    Return 0
    Return 0
End Function
Function InputRobotFactory__initFields%(this%)
    InputRobotFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputRobotFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputRobotFactory__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobotFactory__s_getInstance_0%()
    InputRobotFactory__clinit()
    Return InputRobotFactory__sget_inputRobotFactory()
    Return 0
    Return 0
End Function
Function InputRobotFactory__init_0%(this%)
    Local l_graphenv%, l_screens%, l_inputRobotInterface%, l_i%, jfirst_N70404%, jt_0%, l_e%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputRobotFactory__initFields(this)
    Repeat
        l_graphenv = GraphicsEnvironment__s_getLocalGraphicsEnvironment_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_screens = jm_getScreenDevices_0(l_graphenv)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputRobotInterface = 0
        l_i = 0
        jfirst_N70404 = 1
        Repeat
            If (Not jfirst_N70404) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N70404 = 0
            If (Not (l_i < jr_alen(l_screens))) Then
                Exit
            EndIf
            l_inputRobotInterface = InputRobot__new_1(jr_aget(l_screens, l_i))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_concat(jr_str(jls_39c7afe44316e09f), jm_getName_0(l_inputRobotInterface)), this, jr_str(jls_eecd77cb133216bb))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSO(jm_get_0(this), jm_getName_0(l_inputRobotInterface), l_inputRobotInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_concat(jr_str(jls_03972cfb49ccc87c), jr_strOfLong(jm_size_0(InputRobotFactory__uget_hashtable(this)))), this, jr_str(jls_eecd77cb133216bb))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jgetf_EXCEPTION(InputRobotFactory__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(InputRobotFactory__uget_commonStrings(this)))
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
Function InputRobotFactory__new_0%()
    Local this%
    InputRobotFactory__clinit()
    this = jnew(jcid_InputRobotFactory, jsize_InputRobotFactory)
    InputRobotFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputRobotFactory__m_addListener_1__pO%(this%, p_helpSetListenerInterface%)
    Local l_helpSetListenerInterface%
    l_helpSetListenerInterface = p_helpSetListenerInterface
    InputRobotFactory__uset_helpSetListenerInterface(this, l_helpSetListenerInterface)
    Return 0
    Return 0
End Function
Function InputRobotFactory__m_add_1__pO%(this%, p_inputRobotInterface%)
    Local l_inputRobotInterface%, l_helpSet%, l_helpSetEvent%
    l_inputRobotInterface = p_inputRobotInterface
    jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_concat(jr_str(jls_e763261e6bf057bc), jm_getName_0(l_inputRobotInterface)), this, jr_str(jls_34ec78fcc91ffb1e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(jm_get_0(this), jm_getName_0(l_inputRobotInterface), l_inputRobotInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_helpSet = jm_getHelpSet_0(l_inputRobotInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (InputRobotFactory__uget_helpSetListenerInterface(this) <> 0) Then
        If (l_helpSet <> 0) Then
            If (JavaHelpSetNotifier__s_isNotified_1__hO(l_helpSet) = 0) Then
                l_helpSetEvent = HelpSetEvent__new_3(this, l_helpSet, HelpSetEvent__sget_HELPSET_ADDED())
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_helpSetAdded_1__hO(InputRobotFactory__uget_helpSetListenerInterface(this), l_helpSetEvent)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_concat(jr_str(jls_02e155309da013ff), jm_getName_0(l_inputRobotInterface)), this, jr_str(jls_34ec78fcc91ffb1e))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_str(jls_ed3ca1554543f9aa), this, jr_str(jls_34ec78fcc91ffb1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputRobotFactory__m_loadLibraries_0%(this%)
    Local l_set%, l_nameArray%, l_size%, l_index%, jfirst_N71653%, l_inputRobotInterface%
    l_set = jm_keySet_0(jm_get_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_str(jls_d5991a0595a65e15), this, jr_str(jls_42a0f8df4896b1f4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_nameArray)
    l_index = 0
    jfirst_N71653 = 1
    Repeat
        If (Not jfirst_N71653) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71653 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_inputRobotInterface = jm_get_1__hO(InputRobotFactory__s_getInstance_0(), jr_aget(l_nameArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        InputRobotFactory__s_loadLibrary_1__hO(l_inputRobotInterface)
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
Function InputRobotFactory__s_loadLibraries_1__pO%(p_collection%)
    Local l_collection%, l_logUtil%, l_iterator%
    InputRobotFactory__clinit()
    l_collection = p_collection
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jr_str(jls_d5991a0595a65e15), jr_str(jls_6aed8d8d9d2c25c3), jr_str(jls_42a0f8df4896b1f4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_iterator = jm_iterator_0(l_collection)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (jm_hasNext_0(l_iterator) <> 0)
        InputRobotFactory__s_loadLibrary_1__hO(jm_next_0(l_iterator))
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
Function InputRobotFactory__s_loadLibrary_1__pO%(p_inputRobotInterface%)
    Local l_inputRobotInterface%, l_logUtil%, l_securedNativeLibraryInterface%
    InputRobotFactory__clinit()
    l_inputRobotInterface = p_inputRobotInterface
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (InterfaceUtil__s_isImplemented_2__hUO(jr_str(jls_14f8c8701acdb216), l_inputRobotInterface) <> 0) Then
        jm_putF_3__hSSS(l_logUtil, jr_concat(jr_str(jls_1fa956c2aee1195c), jm_getName_0(l_inputRobotInterface)), jr_str(jls_6aed8d8d9d2c25c3), jr_str(jls_42a0f8df4896b1f4))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_securedNativeLibraryInterface = l_inputRobotInterface
        jm_load_0(l_securedNativeLibraryInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputRobotFactory__m_unloadLibraries_0%(this%)
    Local l_set%, l_inputRobotInterface%, l_inputRobotArray%, l_size%, l_index%, jfirst_N72668%
    Local l_securedNativeLibraryInterface%
    jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_str(jls_92547cb6d2f13a27), this, jr_str(jls_4f678461e5c35f4d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(jm_get_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputRobotInterface = 0
    l_inputRobotArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_inputRobotArray)
    l_index = 0
    jfirst_N72668 = 1
    Repeat
        If (Not jfirst_N72668) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72668 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_inputRobotInterface = jm_get_1__hO(this, jr_aget(l_inputRobotArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (InterfaceUtil__s_isImplemented_2__hUO(jr_str(jls_14f8c8701acdb216), l_inputRobotInterface) <> 0) Then
            jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_concat(jr_str(jls_778a18ed90388c80), jm_getName_0(l_inputRobotInterface)), this, jr_str(jls_4f678461e5c35f4d))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_securedNativeLibraryInterface = l_inputRobotInterface
            jm_unload_0(l_securedNativeLibraryInterface)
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
Function InputRobotFactory__m_get_0%(this%)
    Return InputRobotFactory__uget_hashtable(this)
    Return 0
    Return 0
End Function
Function InputRobotFactory__m_get_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jm_putF_3__hSOS(InputRobotFactory__uget_logUtil(this), jr_concat(jr_str(jls_a881e17d2cb268c6), l_name), this, jr_str(jls_eecd77cb133216bb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_get_1__hS(InputRobotFactory__uget_hashtable(this), l_name)
    Return 0
    Return 0
End Function
; jstr jls_02e155309da013ff "Null HelpSet For: "
; jstr jls_03972cfb49ccc87c "Number Of Robots: "
; jstr jls_14f8c8701acdb216 "SecuredNativeLibraryInterface"
; jstr jls_1fa956c2aee1195c "Loading Library: "
; jstr jls_34ec78fcc91ffb1e "add"
; jstr jls_39c7afe44316e09f "Adding Robot: "
; jstr jls_42a0f8df4896b1f4 "loadLibraries"
; jstr jls_4f678461e5c35f4d "unloadLibraries"
; jstr jls_6aed8d8d9d2c25c3 "InputRobotFactory"
; jstr jls_778a18ed90388c80 "Unloading Library: "
; jstr jls_92547cb6d2f13a27 "Unloading Libraries"
; jstr jls_a881e17d2cb268c6 "Getting Robot: "
; jstr jls_d5991a0595a65e15 "Loading Libraries"
; jstr jls_e763261e6bf057bc "Adding InputRobotInterface: "
; jstr jls_ed3ca1554543f9aa "No HelpSet Listener"
; jstr jls_eecd77cb133216bb "getRobots"


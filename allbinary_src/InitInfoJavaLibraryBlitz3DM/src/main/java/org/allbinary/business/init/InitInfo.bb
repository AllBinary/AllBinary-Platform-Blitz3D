; jpackage org.allbinary.business.init
; jclass InitInfo extends Object
; jfield InitInfo TESTING MAINPATH TESTHTMLPATH testing mainPath testHtmlPath hasRead
Global InitInfo__sinit% = 0
Global InitInfo__sv_instance% = 0
Function InitInfo__sget_instance%()
    InitInfo__clinit()
    Return InitInfo__sv_instance
    Return 0
End Function
Function InitInfo__sset_instance%(v%)
    InitInfo__clinit()
    InitInfo__sv_instance = v
    Return v
    Return 0
End Function
Function InitInfo__clinit%()
    If (InitInfo__sinit <> 0) Then
        Return 0
    EndIf
    InitInfo__sinit = 1
    Object__clinit()
    InitInfo__sv_instance = InitInfo__new_0()
    Return 0
    Return 0
End Function
Function InitInfo__initFields%(this%)
    InitInfo__uset_TESTING(this, jr_str(jls_907953dcbd01ad68))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfo__uset_MAINPATH(this, jr_str(jls_f4f1510835be2fed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfo__uset_TESTHTMLPATH(this, jr_str(jls_0a67aaeefa182f20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfo__uset_testing(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfo__uset_mainPath(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfo__uset_testHtmlPath(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfo__uset_hasRead(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo__s_getInstance_0%()
    InitInfo__clinit()
    Return InitInfo__sget_instance()
    Return 0
    Return 0
End Function
Function InitInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function InitInfo__new_0%()
    Local this%
    InitInfo__clinit()
    this = jnew(jcid_InitInfo, jsize_InitInfo)
    InitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitInfo__m_set_0%(this%)
    Local l_initInfoEntity%, jt_0%, l_e%
    Repeat
        l_initInfoEntity = InitInfoEntity__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_put_3__hSSS(jr_str(jls_7a8dbc3b9a7dd3a7), jr_str(jls_b50f029916193e82), jr_str(jls_4d3be1c35a72b936))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_is_0(l_initInfoEntity) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                PreLogUtil__s_put_3__hSSS(jr_str(jls_732f3800bc45eddf), jr_str(jls_b50f029916193e82), jr_str(jls_4d3be1c35a72b936))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_add_0(l_initInfoEntity)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                PreLogUtil__s_put_3__hSSS(jr_str(jls_3ac340832f29c115), jr_str(jls_b50f029916193e82), jr_str(jls_4d3be1c35a72b936))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_update_0(l_initInfoEntity)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        InitInfo__uset_hasRead(this, 0)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jr_str(jls_cb5e100e5a9a3e7f), jr_str(jls_b50f029916193e82), jr_str(jls_4d3be1c35a72b936), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo__m_set_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, jt_0%, l_e%
    l_hashMap = p_hashMap
    Repeat
        InitInfo__uset_testing(this, jm_get_1__hS(l_hashMap, InitInfo__uget_TESTING(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        InitInfo__uset_mainPath(this, AbPath__new_2(jm_get_1__hS(l_hashMap, InitInfo__uget_MAINPATH(this)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        InitInfo__uset_testHtmlPath(this, AbPath__new_2(jm_get_1__hS(l_hashMap, InitInfo__uget_TESTHTMLPATH(this)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jr_str(jls_cb5e100e5a9a3e7f), jr_str(jls_b50f029916193e82), jr_str(jls_4d3be1c35a72b936), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo__m_get_0%(this%)
    Local l_initInfoEntity%, jt_0%, l_e%
    Repeat
        InitInfo__uset_testing(this, 0)
        InitInfo__uset_mainPath(this, 0)
        InitInfo__uset_testHtmlPath(this, 0)
        l_initInfoEntity = InitInfoEntity__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_get_0(l_initInfoEntity)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jr_str(jls_cb5e100e5a9a3e7f), jr_str(jls_b50f029916193e82), jr_str(jls_4d3be1c35a72b936), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo__m_setHasRead_1__pZ%(this%, p_value%)
    Local l_value%
    l_value = p_value
    InitInfo__uset_hasRead(this, l_value)
    Return 0
    Return 0
End Function
Function InitInfo__m_updateIfNeeded_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (InitInfo__uget_hasRead(this) = 0) Then
            InitInfo__uset_hasRead(this, 1)
            jm_get_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jr_str(jls_cb5e100e5a9a3e7f), jr_str(jls_b50f029916193e82), jr_str(jls_b84d3d3075d951d1), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo__m_isTesting_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_updateIfNeeded_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getFromString_1__hS(BooleanUtil__s_getInstance_0(), InitInfo__uget_testing(this))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jr_str(jls_cb5e100e5a9a3e7f), jr_str(jls_b50f029916193e82), jr_str(jls_b84d3d3075d951d1), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo__m_getTesting_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InitInfo__uget_testing(this)
    Return 0
    Return 0
End Function
Function InitInfo__m_getTestHtmlPath_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (InitInfo__uget_testHtmlPath(this) <> 0) Then
        Return jm_toString_0(InitInfo__uget_testHtmlPath(this))
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo__m_getMainPath_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (InitInfo__uget_mainPath(this) <> 0) Then
        Return jm_toString_0(InitInfo__uget_mainPath(this))
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo__m_setTesting_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    InitInfo__uset_testing(this, l_value)
    Return 0
    Return 0
End Function
Function InitInfo__m_setTestHtmlPath_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    InitInfo__uset_testHtmlPath(this, l_value)
    Return 0
    Return 0
End Function
Function InitInfo__m_setMainPath_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    InitInfo__uset_mainPath(this, l_value)
    Return 0
    Return 0
End Function
Function InitInfo__m_isMainPathValid_1__pO%(this%, p_abPath%)
    Local l_abPath%
    l_abPath = p_abPath
    Return 1
    Return 0
    Return 0
End Function
Function InitInfo__m_isTestHtmlPathValid_1__pO%(this%, p_abPath%)
    Local l_abPath%
    l_abPath = p_abPath
    Return 1
    Return 0
    Return 0
End Function
Function InitInfo__m_isTestingValid_1__pS%(this%, p_testing%)
    Local l_testing%
    l_testing = p_testing
    Return jm_isStringBoolean_1__hS(BooleanUtil__s_getInstance_0(), l_testing)
    Return 0
    Return 0
End Function
Function InitInfo__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, InitInfo__uget_TESTING(this), jm_getTesting_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, InitInfo__uget_MAINPATH(this), jm_getMainPath_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, InitInfo__uget_TESTHTMLPATH(this), jm_getTestHtmlPath_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
; jstr jls_0a67aaeefa182f20 "TESTHTMLPATH"
; jstr jls_3ac340832f29c115 "update"
; jstr jls_4d3be1c35a72b936 "set()"
; jstr jls_732f3800bc45eddf "adding"
; jstr jls_7a8dbc3b9a7dd3a7 "created entity"
; jstr jls_907953dcbd01ad68 "TESTING"
; jstr jls_b50f029916193e82 "InitInfo"
; jstr jls_b84d3d3075d951d1 "updateIfNeeded()"
; jstr jls_cb5e100e5a9a3e7f "error"
; jstr jls_f4f1510835be2fed "MAINPATH"


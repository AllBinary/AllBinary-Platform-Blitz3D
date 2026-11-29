; jpackage org.allbinary.business.installer
; jclass InitDb extends Object
; jfield InitDb anyType METHOD_CALL_GET_HOST_NAME METHOD_CALL_ADD_USERS METHOD_CALL_ADD_DATABASES METHOD_CALL_ADD_TABLES METHOD_CALL_TEMP_MAIN_PATH METHOD_CALL_MAIN_PATH
Global InitDb__sinit% = 0
Function InitDb__clinit%()
    If (InitDb__sinit <> 0) Then
        Return 0
    EndIf
    InitDb__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InitDb__initFields%(this%)
    InitDb__uset_METHOD_CALL_GET_HOST_NAME(this, jr_str(jls_e5e4729cf9509f13))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDb__uset_METHOD_CALL_ADD_USERS(this, jr_str(jls_f672e9303188a240))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDb__uset_METHOD_CALL_ADD_DATABASES(this, jr_str(jls_ec57e7f5db41f88d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDb__uset_METHOD_CALL_ADD_TABLES(this, jr_str(jls_80b552f4f8b18ec2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDb__uset_METHOD_CALL_TEMP_MAIN_PATH(this, jr_str(jls_fa6ecdf0a23fedc5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDb__uset_METHOD_CALL_MAIN_PATH(this, jr_str(jls_45f1f4468a51f046))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDb__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDb__initFields(this)
    Return 0
    Return 0
End Function
Function InitDb__new_0%()
    Local this%
    InitDb__clinit()
    this = jnew(jcid_InitDb, jsize_InitDb)
    InitDb__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitDb__init_1%(this%, p_dbConnectionInfo%)
    Local l_dbConnectionInfo%
    l_dbConnectionInfo = p_dbConnectionInfo
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDb__initFields(this)
    Return 0
    Return 0
End Function
Function InitDb__new_1%(p_dbConnectionInfo%)
    Local this%
    InitDb__clinit()
    this = jnew(jcid_InitDb, jsize_InitDb)
    InitDb__init_1(this, p_dbConnectionInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitDb__m_setHelper_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    InitDb__uset_anyType(this, l_anyType)
    Return 0
    Return 0
End Function
Function InitDb__m_getHelper_0%(this%)
    Return InitDb__uget_anyType(this)
    Return 0
    Return 0
End Function
Function InitDb__m_getHostName_0%(this%)
    Local l_dynamicClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_dynamicClass = jr_classNameOf(InitDb__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_dynamicClass, InitDb__uget_METHOD_CALL_GET_HOST_NAME(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, InitDb__uget_anyType(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDb__m_addUsers_0%(this%)
    Local l_dynamicClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_dynamicClass = jr_classNameOf(InitDb__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_dynamicClass, InitDb__uget_METHOD_CALL_ADD_USERS(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, InitDb__uget_anyType(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_result)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDb__m_addDatabases_0%(this%)
    Local l_dynamicClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_dynamicClass = jr_classNameOf(InitDb__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_dynamicClass, InitDb__uget_METHOD_CALL_ADD_DATABASES(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, InitDb__uget_anyType(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_result)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDb__m_addTables_0%(this%)
    Local l_dynamicClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_dynamicClass = jr_classNameOf(InitDb__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_dynamicClass, InitDb__uget_METHOD_CALL_ADD_TABLES(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, InitDb__uget_anyType(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_result)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDb__m_useTemporaryMainPath_0%(this%)
    Local l_dynamicClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_dynamicClass = jr_classNameOf(InitDb__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_dynamicClass, InitDb__uget_METHOD_CALL_TEMP_MAIN_PATH(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, InitDb__uget_anyType(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_result)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDb__m_useNormalMainPath_0%(this%)
    Local l_dynamicClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_dynamicClass = jr_classNameOf(InitDb__uget_anyType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_dynamicClass, InitDb__uget_METHOD_CALL_MAIN_PATH(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, InitDb__uget_anyType(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_result)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_45f1f4468a51f046 "useNormalMainPath"
; jstr jls_80b552f4f8b18ec2 "addTables"
; jstr jls_e5e4729cf9509f13 "getHostName"
; jstr jls_ec57e7f5db41f88d "addDatabases"
; jstr jls_f672e9303188a240 "addUsers"
; jstr jls_fa6ecdf0a23fedc5 "useTemporaryMainPath"


; jpackage org.allbinary.business.init.db
; jclass DbConnectionInfo extends Object implements DatabaseConnectionInfoInterface
; jfield DbConnectionInfo jdbcDriver name userName password schema server port url host SCHEMA_SEP USER_NAME_KEY PASSWORD_KEY
Global DbConnectionInfo__sinit% = 0
Function DbConnectionInfo__clinit%()
    If (DbConnectionInfo__sinit <> 0) Then
        Return 0
    EndIf
    DbConnectionInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DbConnectionInfo__initFields%(this%)
    DbConnectionInfo__uset_SCHEMA_SEP(this, jr_str(jls_2b42b6c29c15dfb0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbConnectionInfo__uset_USER_NAME_KEY(this, jr_str(jls_74b6bab7edc13cc5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbConnectionInfo__uset_PASSWORD_KEY(this, jr_str(jls_199e77ba29d82ca2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbConnectionInfo__initFields(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__new_0%()
    Local this%
    DbConnectionInfo__clinit()
    this = jnew(jcid_DbConnectionInfo, jsize_DbConnectionInfo)
    DbConnectionInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DbConnectionInfo__m_updateUrl_0%(this%)
    Local l_stringBuffer%
    jm_updateHost_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getHost_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getUserNameKey_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getUserName_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getPasswordKey_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getPassword_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbConnectionInfo__uset_url(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getUrl_0%(this%)
    Return DbConnectionInfo__uget_url(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getJdbcDriver_0%(this%)
    Return DbConnectionInfo__uget_jdbcDriver(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getName_0%(this%)
    Return DbConnectionInfo__uget_name(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getUserName_0%(this%)
    Return DbConnectionInfo__uget_userName(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getPassword_0%(this%)
    Return DbConnectionInfo__uget_password(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_updateHost_0%(this%)
    Local l_stringBuffer%, jt_0%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getSchema_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DbConnectionInfo__uget_SCHEMA_SEP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getServer_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getPort_0(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_length_0(jm_getPort_0(this)) > 1)
    EndIf
    If jt_0 Then
        jm_append_1__hS(l_stringBuffer, jgetf_COLON(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1(l_stringBuffer, jr_strOf(jm_getPort_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbConnectionInfo__uset_host(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getHost_0%(this%)
    Return DbConnectionInfo__uget_host(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getSchema_0%(this%)
    Return DbConnectionInfo__uget_schema(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getServer_0%(this%)
    Return DbConnectionInfo__uget_server(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getPort_0%(this%)
    Return DbConnectionInfo__uget_port(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_setJdbcDriver_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DbConnectionInfo__uset_jdbcDriver(this, l_value)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DbConnectionInfo__uset_name(this, l_value)
    jm_updateUrl_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_setUserName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DbConnectionInfo__uset_userName(this, l_value)
    jm_updateUrl_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_setPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DbConnectionInfo__uset_password(this, l_value)
    jm_updateUrl_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_setSchema_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DbConnectionInfo__uset_schema(this, l_value)
    jm_updateUrl_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_setServer_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DbConnectionInfo__uset_server(this, l_value)
    jm_updateUrl_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_setPort_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DbConnectionInfo__uset_port(this, l_value)
    jm_updateUrl_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getUserNameKey_0%(this%)
    Return DbConnectionInfo__uget_USER_NAME_KEY(this)
    Return 0
    Return 0
End Function
Function DbConnectionInfo__m_getPasswordKey_0%(this%)
    Return DbConnectionInfo__uget_PASSWORD_KEY(this)
    Return 0
    Return 0
End Function
; jstr jls_199e77ba29d82ca2 "&password="
; jstr jls_2b42b6c29c15dfb0 "://"
; jstr jls_74b6bab7edc13cc5 "?user="


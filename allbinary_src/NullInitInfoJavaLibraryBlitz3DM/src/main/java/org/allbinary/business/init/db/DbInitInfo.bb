; jpackage org.allbinary.business.init.db
; jclass DbInitInfo extends DbConnectionInfo
Global DbInitInfo__sinit% = 0
Function DbInitInfo__clinit%()
    If (DbInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    DbInitInfo__sinit = 1
    DbConnectionInfo__clinit()
    Return 0
    Return 0
End Function
Function DbInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function DbInitInfo__init_2%(this%, p_initFileName%, p_read%)
    Local l_initFileName%, l_read%
    l_initFileName = p_initFileName
    l_read = p_read
    DbConnectionInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function DbInitInfo__new_2%(p_initFileName%, p_read%)
    Local this%
    DbInitInfo__clinit()
    this = jnew(jcid_DbInitInfo, jsize_DbInitInfo)
    DbInitInfo__init_2(this, p_initFileName, p_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DbInitInfo__m_getUrl_0%(this%)
    Local l_url%
    l_url = DbConnectionInfo__m_getUrl_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_040cb6176596217b), l_url), this, jr_str(jls_68d983b12c3241b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_url
    Return 0
    Return 0
End Function
Function DbInitInfo__m_write_0%(this%)
    Return 0
    Return 0
End Function
Function DbInitInfo__m_load_0%(this%)
    Return 0
    Return 0
End Function
Function DbInitInfo__m_setHasRead_1__pZ%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
; jstr jls_040cb6176596217b "Url: "
; jstr jls_68d983b12c3241b9 "getUrl"


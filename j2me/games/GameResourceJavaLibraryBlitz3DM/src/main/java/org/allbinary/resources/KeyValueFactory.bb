; jpackage org.allbinary.resources
; jclass KeyValueFactory extends Object
; jfield KeyValueFactory MAP
Global KeyValueFactory__sinit% = 0
Global KeyValueFactory__sv_instance% = 0
Function KeyValueFactory__sget_instance%()
    KeyValueFactory__clinit()
    Return KeyValueFactory__sv_instance
    Return 0
End Function
Function KeyValueFactory__sset_instance%(v%)
    KeyValueFactory__clinit()
    KeyValueFactory__sv_instance = v
    Return v
    Return 0
End Function
Function KeyValueFactory__clinit%()
    If (KeyValueFactory__sinit <> 0) Then
        Return 0
    EndIf
    KeyValueFactory__sinit = 1
    Object__clinit()
    KeyValueFactory__sv_instance = KeyValueFactory__new_0()
    Return 0
    Return 0
End Function
Function KeyValueFactory__initFields%(this%)
    KeyValueFactory__uset_MAP(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValueFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return KeyValueFactory__initFields(this)
    Return 0
End Function
Function KeyValueFactory__new_0%()
    Local this%
    KeyValueFactory__clinit()
    this = jnew(jcid_KeyValueFactory, jsize_KeyValueFactory)
    KeyValueFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyValueFactory__s_getInstance_0%()
    KeyValueFactory__clinit()
    Return KeyValueFactory__sget_instance()
    Return 0
    Return 0
End Function
Function KeyValueFactory__m_get_1__pS%(this%, p_key%)
    Local l_key%
    l_key = p_key
    If (jm_containsKey_1__hO__xAny(KeyValueFactory__uget_MAP(this), l_key) = 0) Then
        Return l_key
    EndIf
    Return jm_get_1__hO__xAny(KeyValueFactory__uget_MAP(this), l_key)
    Return 0
    Return 0
End Function


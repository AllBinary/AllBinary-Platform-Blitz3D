; jpackage org.allbinary.util
; jclass HashtableUtil extends Object
; jfield HashtableUtil enumerationUtil
Global HashtableUtil__sinit% = 0
Global HashtableUtil__sv_instance% = 0
Function HashtableUtil__sget_instance%()
    HashtableUtil__clinit()
    Return HashtableUtil__sv_instance
    Return 0
End Function
Function HashtableUtil__sset_instance%(v%)
    HashtableUtil__clinit()
    HashtableUtil__sv_instance = v
    Return v
    Return 0
End Function
Function HashtableUtil__clinit%()
    If (HashtableUtil__sinit <> 0) Then
        Return 0
    EndIf
    HashtableUtil__sinit = 1
    Object__clinit()
    HashtableUtil__sv_instance = HashtableUtil__new_0()
    Return 0
    Return 0
End Function
Function HashtableUtil__initFields%(this%)
    HashtableUtil__uset_enumerationUtil(this, EnumerationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HashtableUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HashtableUtil__initFields(this)
    Return 0
End Function
Function HashtableUtil__new_0%()
    Local this%
    HashtableUtil__clinit()
    this = jnew(jcid_HashtableUtil, jsize_HashtableUtil)
    HashtableUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HashtableUtil__s_getInstance_0%()
    HashtableUtil__clinit()
    Return HashtableUtil__sget_instance()
    Return 0
    Return 0
End Function
Function HashtableUtil__m_putAll_2__pOO%(this%, p_fromHashtable%, p_hashtable%)
    Local l_fromHashtable%, l_hashtable%, l_enumeration%, l_keyCanBeNull%, l_valueCanBeNull%
    l_fromHashtable = p_fromHashtable
    l_hashtable = p_hashtable
    l_enumeration = jm_keys_0(l_fromHashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyCanBeNull = 0
    l_valueCanBeNull = 0
    While (jm_hasMoreElements_1__hO__xEnumeration(HashtableUtil__uget_enumerationUtil(this), l_enumeration) <> 0)
        l_keyCanBeNull = jm_nextElement_1__hO__xEnumeration(HashtableUtil__uget_enumerationUtil(this), l_enumeration)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_valueCanBeNull = jm_get_1__hO__xAny(l_hashtable, l_keyCanBeNull)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_valueCanBeNull = 0) Then
        Else
            jm_put_2__hOO__xAny_Any(l_hashtable, l_keyCanBeNull, l_valueCanBeNull)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HashtableUtil__m_getKeysAsArray_1__pO%(this%, p_hashtable%)
    Local l_hashtable%, l_objectArray%, l_index%, l_enumeration%, jt_0%, jt_1%
    l_hashtable = p_hashtable
    l_objectArray = jr_newArray(jm_size_0(l_hashtable))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    l_enumeration = jm_keys_0(l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (jm_hasMoreElements_1__hO__xEnumeration(HashtableUtil__uget_enumerationUtil(this), l_enumeration) <> 0)
        jt_1 = l_objectArray
        jt_0 = l_index
        l_index = l_index + 1
        jr_aset(jt_1, jt_0, jm_nextElement_1__hO__xEnumeration(HashtableUtil__uget_enumerationUtil(this), l_enumeration))
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_objectArray
    Return 0
    Return 0
End Function
Function HashtableUtil__m_getKeysAsList_1__pO%(this%, p_hashtable%)
    Local l_hashtable%, l_list%, l_enumeration%
    l_hashtable = p_hashtable
    l_list = BasicArrayListS__new_1(jm_size_0(l_hashtable))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_enumeration = jm_keys_0(l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (jm_hasMoreElements_1__hO__xEnumeration(HashtableUtil__uget_enumerationUtil(this), l_enumeration) <> 0)
        jm_add_1__hU(l_list, jm_nextElement_1__hO__xEnumeration(HashtableUtil__uget_enumerationUtil(this), l_enumeration))
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_list
    Return 0
    Return 0
End Function


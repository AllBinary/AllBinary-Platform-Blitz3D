; jpackage org.allbinary.logic.util.cache
; jclass KeylessBasicArrayListCache extends IndexedBasicArrayListCache
; jfield KeylessBasicArrayListCache logUtil basicArrayListUtil
Global KeylessBasicArrayListCache__sinit% = 0
Function KeylessBasicArrayListCache__clinit%()
    If (KeylessBasicArrayListCache__sinit <> 0) Then
        Return 0
    EndIf
    KeylessBasicArrayListCache__sinit = 1
    IndexedBasicArrayListCache__clinit()
    Return 0
    Return 0
End Function
Function KeylessBasicArrayListCache__initFields%(this%)
    KeylessBasicArrayListCache__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeylessBasicArrayListCache__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeylessBasicArrayListCache__init_0%(this%)
    IndexedBasicArrayListCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeylessBasicArrayListCache__initFields(this)
    Return 0
    Return 0
End Function
Function KeylessBasicArrayListCache__new_0%()
    Local this%
    KeylessBasicArrayListCache__clinit()
    this = jnew(jcid_KeylessBasicArrayListCache, jsize_KeylessBasicArrayListCache)
    KeylessBasicArrayListCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeylessBasicArrayListCache__m_get_0%(this%)
    Local l_list%, jt_0%, l_e%
    Repeat
        If (KeylessBasicArrayListCache__uget_index(this) >= jm_size_0(KeylessBasicArrayListCache__uget_list(this))) Then
            jm_addDefault_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_list = jm_getAt_1__hU(this, (KeylessBasicArrayListCache__uset_index(this, (KeylessBasicArrayListCache__uget_index(this) + 1)) - 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_list
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(KeylessBasicArrayListCache__uget_logUtil(this), jgetf_EXCEPTION(KeylessBasicArrayListCache__uget_commonStrings(this)), this, jgetf_GET(KeylessBasicArrayListCache__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getImmutableInstance_0(KeylessBasicArrayListCache__uget_basicArrayListUtil(this))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeylessBasicArrayListCache__m_clear_0%(this%)
    Local l_basicArrayList%, l_index%, jfirst_N68422%
    IndexedBasicArrayListCache__m_clear_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicArrayList = 0
    l_index = (jm_size_0(KeylessBasicArrayListCache__uget_list(this)) - 1)
    jfirst_N68422 = 1
    Repeat
        If (Not jfirst_N68422) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68422 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_basicArrayList = (jr_aget(jgetf_objectArray(KeylessBasicArrayListCache__uget_list(this)), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(l_basicArrayList)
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
Function KeylessBasicArrayListCache__m_log_0%(this%)
    Local l_stringBuffer%, l_S_LABEL%, l_basicArrayList%, l_index%, jfirst_N68816%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2213f3abd15db4ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(KeylessBasicArrayListCache__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_S_LABEL = jr_str(jls_4c456cc99bc5edac)
    l_basicArrayList = 0
    l_index = (jm_size_0(KeylessBasicArrayListCache__uget_list(this)) - 1)
    jfirst_N68816 = 1
    Repeat
        If (Not jfirst_N68816) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68816 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_S_LABEL)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicArrayList = (jr_aget(jgetf_objectArray(KeylessBasicArrayListCache__uget_list(this)), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_basicArrayList))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_2213f3abd15db4ef "S: "
; jstr jls_4c456cc99bc5edac " s: "


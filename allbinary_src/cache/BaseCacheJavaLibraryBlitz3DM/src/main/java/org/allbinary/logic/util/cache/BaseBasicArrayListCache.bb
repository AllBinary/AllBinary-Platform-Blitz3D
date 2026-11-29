; jpackage org.allbinary.logic.util.cache
; jclass BaseBasicArrayListCache extends Object
; jfield BaseBasicArrayListCache list
Global BaseBasicArrayListCache__sinit% = 0
Function BaseBasicArrayListCache__clinit%()
    If (BaseBasicArrayListCache__sinit <> 0) Then
        Return 0
    EndIf
    BaseBasicArrayListCache__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseBasicArrayListCache__initFields%(this%)
    BaseBasicArrayListCache__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseBasicArrayListCache__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseBasicArrayListCache__initFields(this)
    Return 0
End Function
Function BaseBasicArrayListCache__new_0%()
    Local this%
    BaseBasicArrayListCache__clinit()
    this = jnew(jcid_BaseBasicArrayListCache, jsize_BaseBasicArrayListCache)
    BaseBasicArrayListCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseBasicArrayListCache__m_log_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2213f3abd15db4ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(BaseBasicArrayListCache__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_2213f3abd15db4ef "S: "


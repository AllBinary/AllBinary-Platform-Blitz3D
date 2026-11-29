; jpackage org.allbinary.data.tables.category
; jclass CategoryEntityFactory extends Object
; jfield CategoryEntityFactory logUtil
Global CategoryEntityFactory__sinit% = 0
Global CategoryEntityFactory__sv_instance% = 0
Function CategoryEntityFactory__sget_instance%()
    CategoryEntityFactory__clinit()
    Return CategoryEntityFactory__sv_instance
    Return 0
End Function
Function CategoryEntityFactory__sset_instance%(v%)
    CategoryEntityFactory__clinit()
    CategoryEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CategoryEntityFactory__clinit%()
    If (CategoryEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    CategoryEntityFactory__sinit = 1
    Object__clinit()
    CategoryEntityFactory__sv_instance = CategoryEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function CategoryEntityFactory__initFields%(this%)
    CategoryEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryEntityFactory__s_getInstance_0%()
    CategoryEntityFactory__clinit()
    Return CategoryEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function CategoryEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryEntityFactory__new_0%()
    Local this%
    CategoryEntityFactory__clinit()
    this = jnew(jcid_CategoryEntityFactory, jsize_CategoryEntityFactory)
    CategoryEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryEntityFactory__m_getCategoryEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return CategoryEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_e23dda8e06c9a0b2), l_e)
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
; jstr jls_e23dda8e06c9a0b2 "getCategoryEntityInstance()"


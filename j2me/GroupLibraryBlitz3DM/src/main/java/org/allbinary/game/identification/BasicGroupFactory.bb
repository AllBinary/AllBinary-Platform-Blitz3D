; jpackage org.allbinary.game.identification
; jclass BasicGroupFactory extends Object
; jfield BasicGroupFactory NAME NO_SUCH_GROUP GOOD ENEMY ENEMY_ON_LEVEL NONE GOOD_ARRAY ENEMY_ARRAY ENEMY_ON_LEVEL_ARRAY NONE_ARRAY
Global BasicGroupFactory__sinit% = 0
Global BasicGroupFactory__sv_instance% = 0
Function BasicGroupFactory__sget_instance%()
    BasicGroupFactory__clinit()
    Return BasicGroupFactory__sv_instance
    Return 0
End Function
Function BasicGroupFactory__sset_instance%(v%)
    BasicGroupFactory__clinit()
    BasicGroupFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicGroupFactory__clinit%()
    If (BasicGroupFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGroupFactory__sinit = 1
    Object__clinit()
    BasicGroupFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function BasicGroupFactory__initFields%(this%)
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%
    BasicGroupFactory__uset_NAME(this, jr_str(jls_039916376a9bd6bf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupFactory__uset_NO_SUCH_GROUP(this, jr_str(jls_30e3377cb3bd21a8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupFactory__uset_GOOD(this, Group__new_2(jr_str(jls_ee70883f3c2c03c1), jr_i16(0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupFactory__uset_ENEMY(this, Group__new_2(jr_str(jls_bb34fca6ea4f9481), jr_i16(1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupFactory__uset_ENEMY_ON_LEVEL(this, Group__new_2(jr_str(jls_39b8a1ecef3cfac8), jr_i16(2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupFactory__uset_NONE(this, Group__new_2(jr_str(jls_8880179e4b61fa90), jr_i16(3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, BasicGroupFactory__uget_GOOD(this))
    BasicGroupFactory__uset_GOOD_ARRAY(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = this
    jt_2 = jr_newArray(1)
    jr_aput(jt_2, 0, BasicGroupFactory__uget_ENEMY(this))
    BasicGroupFactory__uset_ENEMY_ARRAY(jt_3, jt_2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_5 = this
    jt_4 = jr_newArray(2)
    jr_aput(jt_4, 0, BasicGroupFactory__uget_ENEMY(this))
    jr_aput(jt_4, 1, BasicGroupFactory__uget_ENEMY_ON_LEVEL(this))
    BasicGroupFactory__uset_ENEMY_ON_LEVEL_ARRAY(jt_5, jt_4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_7 = this
    jt_6 = jr_newArray(1)
    jr_aput(jt_6, 0, BasicGroupFactory__uget_NONE(this))
    BasicGroupFactory__uset_NONE_ARRAY(jt_7, jt_6)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGroupFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicGroupFactory__initFields(this)
    Return 0
End Function
Function BasicGroupFactory__new_0%()
    Local this%
    BasicGroupFactory__clinit()
    this = jnew(jcid_BasicGroupFactory, jsize_BasicGroupFactory)
    BasicGroupFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGroupFactory__s_getInstance_0%()
    BasicGroupFactory__clinit()
    If (BasicGroupFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        BasicGroupFactory__sset_instance(BasicGroupFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return BasicGroupFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_039916376a9bd6bf "GROUP_NAME"
; jstr jls_30e3377cb3bd21a8 "No Such Group: "
; jstr jls_39b8a1ecef3cfac8 "Bad Guys on Level"
; jstr jls_8880179e4b61fa90 "Not On A Team"
; jstr jls_bb34fca6ea4f9481 "Bad Guys"
; jstr jls_ee70883f3c2c03c1 "Good Guys"


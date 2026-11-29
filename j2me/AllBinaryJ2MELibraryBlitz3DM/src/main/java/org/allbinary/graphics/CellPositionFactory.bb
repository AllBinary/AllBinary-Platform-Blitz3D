; jpackage org.allbinary.graphics
; jclass CellPositionFactory extends Object
; jfield CellPositionFactory logUtil NONE cellPositionArray columns rows
Global CellPositionFactory__sinit% = 0
Global CellPositionFactory__sv_SINGLETON% = 0
Function CellPositionFactory__sget_SINGLETON%()
    CellPositionFactory__clinit()
    Return CellPositionFactory__sv_SINGLETON
    Return 0
End Function
Function CellPositionFactory__sset_SINGLETON%(v%)
    CellPositionFactory__clinit()
    CellPositionFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function CellPositionFactory__clinit%()
    If (CellPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    CellPositionFactory__sinit = 1
    Object__clinit()
    CellPositionFactory__sv_SINGLETON = CellPositionFactory__new_0()
    Return 0
    Return 0
End Function
Function CellPositionFactory__initFields%(this%)
    CellPositionFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CellPositionFactory__uset_NONE(this, CellPosition__new_4(($FFFFFFFF), ($FFFFFFFF), ($FFFFFFFF), ($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CellPositionFactory__uset_cellPositionArray(this, jr_newArray2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CellPositionFactory__s_getInstance_0%()
    CellPositionFactory__clinit()
    Return CellPositionFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function CellPositionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CellPositionFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CellPositionFactory__new_0%()
    Local this%
    CellPositionFactory__clinit()
    this = jnew(jcid_CellPositionFactory, jsize_CellPositionFactory)
    CellPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CellPositionFactory__m_init_2__pII%(this%, p_columns%, p_rows%)
    Local l_columns%, l_rows%, l_commonStrings%, l_stringBuffer%, l_column%, jfirst_N68153%
    Local l_row%, jfirst_N68161%
    l_columns = p_columns
    l_rows = p_rows
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7446a503e69c7bfe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_columns)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f15faeeaf2da39f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_rows)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(CellPositionFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_INIT(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CellPositionFactory__uset_cellPositionArray(this, jr_newArray2(l_columns, l_rows))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CellPositionFactory__uset_columns(this, l_columns)
    CellPositionFactory__uset_rows(this, l_rows)
    l_column = 0
    jfirst_N68153 = 1
    Repeat
        If (Not jfirst_N68153) Then
            l_column = (l_column + 1)
        EndIf
        jfirst_N68153 = 0
        If (Not (l_column < l_columns)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N68161 = 1
        Repeat
            If (Not jfirst_N68161) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N68161 = 0
            If (Not (l_row < l_rows)) Then
                Exit
            EndIf
            jm_createInstance_2__hII(this, l_column, l_row)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
Function CellPositionFactory__m_getInstanceColRow_2__pII%(this%, p_i_column%, p_i_row%)
    Local l_i_column%, l_i_row%, jt_0%, l_e%, l_commonStrings%
    l_i_column = p_i_column
    l_i_row = p_i_row
    Repeat
        Return jr_aget(jr_aget(CellPositionFactory__uget_cellPositionArray(this), l_i_column), l_i_row)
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
        jm_put_4__hSOSU(CellPositionFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_879bdc1b9b3f473f)), jm_getColumns_0(this)), jr_str(jls_f15faeeaf2da39f0)), jm_getRows_0(this)), jr_str(jls_bcffd5942a562d28)), l_i_column), jr_str(jls_62e5a3434989faa9)), l_i_row)), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return CellPositionFactory__uget_NONE(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CellPositionFactory__m_createInstance_2__pII%(this%, p_i_column%, p_i_row%)
    Local l_i_column%, l_i_row%, l_cellPositionCanBeNull%
    l_i_column = p_i_column
    l_i_row = p_i_row
    l_cellPositionCanBeNull = jr_aget(jr_aget(CellPositionFactory__uget_cellPositionArray(this), l_i_column), l_i_row)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_cellPositionCanBeNull = 0) Then
        l_cellPositionCanBeNull = CellPosition__new_4(l_i_column, l_i_row, CellPositionFactory__uget_columns(this), CellPositionFactory__uget_rows(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(jr_aget(CellPositionFactory__uget_cellPositionArray(this), l_i_column), l_i_row, l_cellPositionCanBeNull)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_cellPositionCanBeNull
    Return 0
    Return 0
End Function
Function CellPositionFactory__m_getColumns_0%(this%)
    Return CellPositionFactory__uget_columns(this)
    Return 0
    Return 0
End Function
Function CellPositionFactory__m_getRows_0%(this%)
    Return CellPositionFactory__uget_rows(this)
    Return 0
    Return 0
End Function
; jstr jls_62e5a3434989faa9 " row: "
; jstr jls_7446a503e69c7bfe "Init: columns: "
; jstr jls_879bdc1b9b3f473f "columns: "
; jstr jls_bcffd5942a562d28 " col: "
; jstr jls_f15faeeaf2da39f0 " rows: "


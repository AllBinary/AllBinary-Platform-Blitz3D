; jpackage org.allbinary.logic.visual.dhtml.html.table
; jclass HtmlTableData extends Object
; jfield HtmlTableData LEFT RIGHT NONE TOP BOTTOM TOPBOT SIDES ALL BORDERED BASIC ROWS FRAMES
Global HtmlTableData__sinit% = 0
Global HtmlTableData__sv_instance% = 0
Function HtmlTableData__sget_instance%()
    HtmlTableData__clinit()
    Return HtmlTableData__sv_instance
    Return 0
End Function
Function HtmlTableData__sset_instance%(v%)
    HtmlTableData__clinit()
    HtmlTableData__sv_instance = v
    Return v
    Return 0
End Function
Function HtmlTableData__clinit%()
    If (HtmlTableData__sinit <> 0) Then
        Return 0
    EndIf
    HtmlTableData__sinit = 1
    Object__clinit()
    HtmlTableData__sv_instance = HtmlTableData__new_0()
    Return 0
    Return 0
End Function
Function HtmlTableData__initFields%(this%)
    Local jt_0%, jt_1%
    HtmlTableData__uset_LEFT(this, jgetf_LEFT(CommonStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_RIGHT(this, jgetf_RIGHT(CommonStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_NONE(this, jr_str(jls_334c4a4c42fdb79d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_TOP(this, jr_str(jls_b28354b543375bfa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_BOTTOM(this, jr_str(jls_71f262d796bed1ab))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_TOPBOT(this, jr_str(jls_0980ddbdc395ac21))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_SIDES(this, jr_str(jls_f1cf65514c705b0b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_ALL(this, jr_str(jls_a181a603769c1f98))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_BORDERED(this, jr_str(jls_2de42fbb00305f82))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_BASIC(this, jr_str(jls_f17aaabc20bfe045))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTableData__uset_ROWS(this, jr_str(jls_df347a373b8f92aa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(7)
    jr_aput(jt_0, 0, HtmlTableData__uget_NONE(this))
    jr_aput(jt_0, 1, HtmlTableData__uget_TOP(this))
    jr_aput(jt_0, 2, HtmlTableData__uget_BOTTOM(this))
    jr_aput(jt_0, 3, HtmlTableData__uget_TOPBOT(this))
    jr_aput(jt_0, 4, HtmlTableData__uget_SIDES(this))
    jr_aput(jt_0, 5, HtmlTableData__uget_ALL(this))
    jr_aput(jt_0, 6, HtmlTableData__uget_BORDERED(this))
    HtmlTableData__uset_FRAMES(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlTableData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HtmlTableData__initFields(this)
    Return 0
End Function
Function HtmlTableData__new_0%()
    Local this%
    HtmlTableData__clinit()
    this = jnew(jcid_HtmlTableData, jsize_HtmlTableData)
    HtmlTableData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlTableData__s_getInstance_0%()
    HtmlTableData__clinit()
    Return HtmlTableData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0980ddbdc395ac21 "topbot"
; jstr jls_2de42fbb00305f82 "border"
; jstr jls_334c4a4c42fdb79d "none"
; jstr jls_71f262d796bed1ab "bottom"
; jstr jls_a181a603769c1f98 "all"
; jstr jls_b28354b543375bfa "top"
; jstr jls_df347a373b8f92aa "rows"
; jstr jls_f17aaabc20bfe045 "basic"
; jstr jls_f1cf65514c705b0b "sides"


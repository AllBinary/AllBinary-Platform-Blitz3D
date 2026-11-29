; jpackage org.allbinary.logic.visual.dhtml.html
; jclass HtmlPostForm extends HtmlForm
Global HtmlPostForm__sinit% = 0
Function HtmlPostForm__clinit%()
    If (HtmlPostForm__sinit <> 0) Then
        Return 0
    EndIf
    HtmlPostForm__sinit = 1
    HtmlForm__clinit()
    Return 0
    Return 0
End Function
Function HtmlPostForm__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlPostForm__init_1%(this%, p_action%)
    Local l_action%
    l_action = p_action
    HtmlForm__init_1(this, l_action)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlPostForm__initFields(this)
    HtmlPostForm__u_setPost_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlPostForm__new_1%(p_action%)
    Local this%
    HtmlPostForm__clinit()
    this = jnew(jcid_HtmlPostForm, jsize_HtmlPostForm)
    HtmlPostForm__init_1(this, p_action)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function


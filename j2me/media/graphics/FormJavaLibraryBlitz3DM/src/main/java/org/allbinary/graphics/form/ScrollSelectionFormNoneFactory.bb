; jpackage org.allbinary.graphics.form
; jclass ScrollSelectionFormNoneFactory extends Object
Global ScrollSelectionFormNoneFactory__sinit% = 0
Function ScrollSelectionFormNoneFactory__clinit%()
    If (ScrollSelectionFormNoneFactory__sinit <> 0) Then
        Return 0
    EndIf
    ScrollSelectionFormNoneFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ScrollSelectionFormNoneFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollSelectionFormNoneFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScrollSelectionFormNoneFactory__initFields(this)
    Return 0
End Function
Function ScrollSelectionFormNoneFactory__new_0%()
    Local this%
    ScrollSelectionFormNoneFactory__clinit()
    this = jnew(jcid_ScrollSelectionFormNoneFactory, jsize_ScrollSelectionFormNoneFactory)
    ScrollSelectionFormNoneFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollSelectionFormNoneFactory__s_getInstance_0%()
    ScrollSelectionFormNoneFactory__clinit()
    Return ScrollSelectionForm__s_getNullScrollSelectionFormHorizontal_0()
    Return 0
    Return 0
End Function


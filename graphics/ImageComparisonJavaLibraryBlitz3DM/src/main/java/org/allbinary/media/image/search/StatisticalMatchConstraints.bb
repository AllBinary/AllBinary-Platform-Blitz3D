; jpackage org.allbinary.media.image.search
; jclass StatisticalMatchConstraints extends Object
Global StatisticalMatchConstraints__sinit% = 0
Function StatisticalMatchConstraints__clinit%()
    If (StatisticalMatchConstraints__sinit <> 0) Then
        Return 0
    EndIf
    StatisticalMatchConstraints__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StatisticalMatchConstraints__initFields%(this%)
    Return 0
    Return 0
End Function
Function StatisticalMatchConstraints__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StatisticalMatchConstraints__initFields(this)
    Return 0
    Return 0
End Function
Function StatisticalMatchConstraints__new_0%()
    Local this%
    StatisticalMatchConstraints__clinit()
    this = jnew(jcid_StatisticalMatchConstraints, jsize_StatisticalMatchConstraints)
    StatisticalMatchConstraints__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function


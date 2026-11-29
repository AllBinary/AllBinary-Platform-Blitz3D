; jpackage org.allbinary.data.tree.dom
; jclass DomData extends Object
Global DomData__sinit% = 0
Global DomData__sv_ID% = 0
Function DomData__sget_ID%()
    DomData__clinit()
    Return DomData__sv_ID
    Return 0
End Function
Function DomData__sset_ID%(v%)
    DomData__clinit()
    DomData__sv_ID = v
    Return v
    Return 0
End Function
Global DomData__sv_CHILD% = 0
Function DomData__sget_CHILD%()
    DomData__clinit()
    Return DomData__sv_CHILD
    Return 0
End Function
Function DomData__sset_CHILD%(v%)
    DomData__clinit()
    DomData__sv_CHILD = v
    Return v
    Return 0
End Function
Global DomData__sv_NAME% = 0
Function DomData__sget_NAME%()
    DomData__clinit()
    Return DomData__sv_NAME
    Return 0
End Function
Function DomData__sset_NAME%(v%)
    DomData__clinit()
    DomData__sv_NAME = v
    Return v
    Return 0
End Function
Global DomData__sv_VALUE% = 0
Function DomData__sget_VALUE%()
    DomData__clinit()
    Return DomData__sv_VALUE
    Return 0
End Function
Function DomData__sset_VALUE%(v%)
    DomData__clinit()
    DomData__sv_VALUE = v
    Return v
    Return 0
End Function
Global DomData__sv_INDEX% = 0
Function DomData__sget_INDEX%()
    DomData__clinit()
    Return DomData__sv_INDEX
    Return 0
End Function
Function DomData__sset_INDEX%(v%)
    DomData__clinit()
    DomData__sv_INDEX = v
    Return v
    Return 0
End Function
Function DomData__clinit%()
    If (DomData__sinit <> 0) Then
        Return 0
    EndIf
    DomData__sinit = 1
    Object__clinit()
    DomData__sv_ID = jr_str(jls_b80bb7740288fda1)
    DomData__sv_CHILD = jr_str(jls_1b7d5726533ab525)
    DomData__sv_NAME = jr_str(jls_b068931cc450442b)
    DomData__sv_VALUE = jr_str(jls_2063c1608d6e0baf)
    DomData__sv_INDEX = jr_str(jls_6a992d5529f459a4)
    Return 0
    Return 0
End Function
Function DomData__initFields%(this%)
    Return 0
    Return 0
End Function
Function DomData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DomData__initFields(this)
    Return 0
    Return 0
End Function
Function DomData__new_0%()
    Local this%
    DomData__clinit()
    this = jnew(jcid_DomData, jsize_DomData)
    DomData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1b7d5726533ab525 "child"
; jstr jls_2063c1608d6e0baf "value"
; jstr jls_6a992d5529f459a4 "index"
; jstr jls_b068931cc450442b "name"
; jstr jls_b80bb7740288fda1 "id"


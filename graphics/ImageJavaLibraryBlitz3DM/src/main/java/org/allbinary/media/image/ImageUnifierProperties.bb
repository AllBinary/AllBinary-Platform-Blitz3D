; jpackage org.allbinary.media.image
; jclass ImageUnifierProperties extends Object
; jfield ImageUnifierProperties rows columns imageUnifierCell
Global ImageUnifierProperties__sinit% = 0
Function ImageUnifierProperties__clinit%()
    If (ImageUnifierProperties__sinit <> 0) Then
        Return 0
    EndIf
    ImageUnifierProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierProperties__initFields(this)
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__new_0%()
    Local this%
    ImageUnifierProperties__clinit()
    this = jnew(jcid_ImageUnifierProperties, jsize_ImageUnifierProperties)
    ImageUnifierProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierProperties__m_getWidth_0%(this%)
    Return (jm_intValue_0(jm_getColumns_0(this)) * jm_intValue_0(jm_getWidth_0(jm_getImageUnifierCell_0(this))))
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__m_getHeight_0%(this%)
    Return (jm_intValue_0(jm_getRows_0(this)) * jm_intValue_0(jm_getHeight_0(jm_getImageUnifierCell_0(this))))
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__m_getRows_0%(this%)
    Return ImageUnifierProperties__uget_rows(this)
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__m_setRows_1__pO%(this%, p_rows%)
    Local l_rows%
    l_rows = p_rows
    ImageUnifierProperties__uset_rows(this, l_rows)
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__m_getColumns_0%(this%)
    Return ImageUnifierProperties__uget_columns(this)
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__m_setColumns_1__pO%(this%, p_columns%)
    Local l_columns%
    l_columns = p_columns
    ImageUnifierProperties__uset_columns(this, l_columns)
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__m_getImageUnifierCell_0%(this%)
    Return ImageUnifierProperties__uget_imageUnifierCell(this)
    Return 0
    Return 0
End Function
Function ImageUnifierProperties__m_setImageUnifierCell_1__pO%(this%, p_imageUnifierCell%)
    Local l_imageUnifierCell%
    l_imageUnifierCell = p_imageUnifierCell
    ImageUnifierProperties__uset_imageUnifierCell(this, l_imageUnifierCell)
    Return 0
    Return 0
End Function


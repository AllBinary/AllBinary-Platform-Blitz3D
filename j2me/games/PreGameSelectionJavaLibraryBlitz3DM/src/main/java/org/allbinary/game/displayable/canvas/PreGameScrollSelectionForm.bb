; jpackage org.allbinary.game.displayable.canvas
; jclass PreGameScrollSelectionForm extends ScrollCurrentSelectionForm
Global PreGameScrollSelectionForm__sinit% = 0
Function PreGameScrollSelectionForm__clinit%()
    If (PreGameScrollSelectionForm__sinit <> 0) Then
        Return 0
    EndIf
    PreGameScrollSelectionForm__sinit = 1
    ScrollCurrentSelectionForm__clinit()
    Return 0
    Return 0
End Function
Function PreGameScrollSelectionForm__initFields%(this%)
    Return 0
    Return 0
End Function
Function PreGameScrollSelectionForm__init_5%(this%, p_title%, p_items%, p_formPaintableFactory%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_formPaintableFactory%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_title = p_title
    l_items = p_items
    l_formPaintableFactory = p_formPaintableFactory
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ScrollCurrentSelectionForm__init_8(this, l_title, l_items, l_formPaintableFactory, 0, 3, 0, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameScrollSelectionForm__initFields(this)
    Return 0
    Return 0
End Function
Function PreGameScrollSelectionForm__new_5%(p_title%, p_items%, p_formPaintableFactory%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    PreGameScrollSelectionForm__clinit()
    this = jnew(jcid_PreGameScrollSelectionForm, jsize_PreGameScrollSelectionForm)
    PreGameScrollSelectionForm__init_5(this, p_title, p_items, p_formPaintableFactory, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreGameScrollSelectionForm__m_init_1__pO%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    ScrollCurrentSelectionForm__m_init_2__hOU(this, l_rectangle, jgetf_TEMP_HORIZONTAL_FORM(FormTypeFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function


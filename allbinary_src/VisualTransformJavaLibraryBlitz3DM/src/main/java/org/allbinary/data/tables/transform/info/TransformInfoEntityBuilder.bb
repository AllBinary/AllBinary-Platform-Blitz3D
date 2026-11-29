; jpackage org.allbinary.data.tables.transform.info
; jclass TransformInfoEntityBuilder extends Object
Global TransformInfoEntityBuilder__sinit% = 0
Function TransformInfoEntityBuilder__clinit%()
    If (TransformInfoEntityBuilder__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoEntityBuilder__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoEntityBuilder__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoEntityBuilder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TransformInfoEntityBuilder__initFields(this)
    Return 0
End Function
Function TransformInfoEntityBuilder__new_0%()
    Local this%
    TransformInfoEntityBuilder__clinit()
    this = jnew(jcid_TransformInfoEntityBuilder, jsize_TransformInfoEntityBuilder)
    TransformInfoEntityBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoEntityBuilder__s_getInstance_0%()
    TransformInfoEntityBuilder__clinit()
    Return TransformInfoEntityFactory__s_getInstance_3__hUUU(TransformInfoObjectConfigGeneratorFactory__s_getInstance_0(), TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0(), TransformInfoHttpStoreFactory__s_getInstance_0())
    Return 0
    Return 0
End Function


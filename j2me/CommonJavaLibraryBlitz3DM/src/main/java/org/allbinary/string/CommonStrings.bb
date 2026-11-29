; jpackage org.allbinary.string
; jclass CommonStrings extends Object
; jfield CommonStrings EMPTY CREATE_IMAGE PLEASE_WAIT PLEASE_WAIT_FOR_SERVER PERIODS LOADING CONSTRUCTOR START END EXCEPTION EXCEPTION_LABEL CLEANUP INIT CLOSE UP DOWN LEFT RIGHT DIRECTION_NAME CREATE REMOVE UPDATE DELETE delete LOAD SAVE ADD DROP INSERT VISIT START_METHOD_NAME END_METHOD_NAME GET PROCESS GET_INSTANCE GET_LIST RUN START_RUNNABLE RUNNING END_RUNNABLE DISABLE ENABLE SUCCESS FAILURE NOT_IMPLEMENTED UNKNOWN ON_EVENT IS_VALID TOSTRING ADD_LISTENER REMOVE_LISTENER SIZE
Global CommonStrings__sinit% = 0
Global CommonStrings__sv_instance% = 0
Function CommonStrings__sget_instance%()
    CommonStrings__clinit()
    Return CommonStrings__sv_instance
    Return 0
End Function
Function CommonStrings__sset_instance%(v%)
    CommonStrings__clinit()
    CommonStrings__sv_instance = v
    Return v
    Return 0
End Function
Function CommonStrings__clinit%()
    If (CommonStrings__sinit <> 0) Then
        Return 0
    EndIf
    CommonStrings__sinit = 1
    Object__clinit()
    CommonStrings__sv_instance = CommonStrings__new_0()
    Return 0
    Return 0
End Function
Function CommonStrings__initFields%(this%)
    Local jt_0%, jt_1%
    CommonStrings__uset_EMPTY(this, jr_str(jls_ce2c8aed9c2fa0cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_CREATE_IMAGE(this, jr_str(jls_b9eb1b4185d1c330))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_PLEASE_WAIT(this, jr_str(jls_e7bf7d83a37666fd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_PLEASE_WAIT_FOR_SERVER(this, jr_str(jls_e0016eee696c72e7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_PERIODS(this, jr_str(jls_2f43b42fd833d1e7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_LOADING(this, jr_str(jls_8524de963f07201e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_CONSTRUCTOR(this, jr_str(jls_678d0a4421b60dc5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_START(this, jr_str(jls_a6122a65eaa676f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_END(this, jr_str(jls_87557f11575c0ad7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_EXCEPTION(this, jr_str(jls_b0d4998a26f5b574))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_EXCEPTION_LABEL(this, jr_str(jls_0351423b6e08d795))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_CLEANUP(this, jr_str(jls_ecfb9f08f09baba9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_INIT(this, jr_str(jls_e37f0136aa3ffaf1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_CLOSE(this, jr_str(jls_716f6b30598ba309))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_UP(this, jr_str(jls_46c48bec0d282018))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_DOWN(this, jr_str(jls_74e8333ad11685ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_LEFT(this, jr_str(jls_811882fecd5c7618))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_RIGHT(this, jr_str(jls_7c4f29407893c334))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(4)
    jr_aput(jt_0, 0, CommonStrings__uget_DOWN(this))
    jr_aput(jt_0, 1, CommonStrings__uget_LEFT(this))
    jr_aput(jt_0, 2, CommonStrings__uget_RIGHT(this))
    jr_aput(jt_0, 3, CommonStrings__uget_UP(this))
    CommonStrings__uset_DIRECTION_NAME(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_CREATE(this, jr_str(jls_686e697538050e46))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_REMOVE(this, jr_str(jls_1063e38cb53d94d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_UPDATE(this, jr_str(jls_06933067aafd4842))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_DELETE(this, jr_str(jls_f2a6c498fb90ee34))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_delete(this, jr_str(jls_099af53f601532db))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_LOAD(this, jr_str(jls_ec4d1eb36b22d197))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_SAVE(this, jr_str(jls_43781db5c40ecc39))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_ADD(this, jr_str(jls_ec211f7c20af43e7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_DROP(this, jr_str(jls_3e679cff5b3a6f6f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_INSERT(this, jr_str(jls_a458be0f08b7e4ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_VISIT(this, jr_str(jls_9de70f6546b2452f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_START_METHOD_NAME(this, CommonStrings__uget_START(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_END_METHOD_NAME(this, jr_str(jls_7f021a1415b86f2d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_GET(this, jr_str(jls_b5eda0a74558a342))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_PROCESS(this, jr_str(jls_5075140835d0bc50))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_GET_INSTANCE(this, jr_str(jls_8bab01028acb0200))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_GET_LIST(this, jr_str(jls_674989dde38b2494))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_RUN(this, jr_str(jls_a53108f7543b75ad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_START_RUNNABLE(this, jr_str(jls_0518627ebf5729f1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_RUNNING(this, jr_str(jls_5bda814c4aedb126))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_END_RUNNABLE(this, jr_str(jls_caecb2aaa2bdb555))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_DISABLE(this, jr_str(jls_0aaa87422396fdd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_ENABLE(this, jr_str(jls_208f156d4a803025))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_SUCCESS(this, jr_str(jls_6ae6fad9f7fba356))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_FAILURE(this, jr_str(jls_b0d0cf9f80227209))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_NOT_IMPLEMENTED(this, jr_str(jls_257b7c54b549ebc8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_UNKNOWN(this, jr_str(jls_88183b946cc5f0e8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_ON_EVENT(this, jr_str(jls_ab428135c2c08fa9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_IS_VALID(this, jr_str(jls_ce74825b5a01c99b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_TOSTRING(this, jr_str(jls_c424b4614133c28b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_ADD_LISTENER(this, jr_str(jls_bf450389ac6a61f1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_REMOVE_LISTENER(this, jr_str(jls_5145d9651a8f34d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStrings__uset_SIZE(this, jr_str(jls_f7bd60b75b29d79b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommonStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CommonStrings__initFields(this)
    Return 0
End Function
Function CommonStrings__new_0%()
    Local this%
    CommonStrings__clinit()
    this = jnew(jcid_CommonStrings, jsize_CommonStrings)
    CommonStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommonStrings__s_getInstance_0%()
    CommonStrings__clinit()
    Return CommonStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0351423b6e08d795 "Exception: "
; jstr jls_0518627ebf5729f1 "Start Runnable"
; jstr jls_06933067aafd4842 "Update"
; jstr jls_099af53f601532db "delete"
; jstr jls_0aaa87422396fdd6 "disable"
; jstr jls_1063e38cb53d94d3 "Remove"
; jstr jls_208f156d4a803025 "enable"
; jstr jls_257b7c54b549ebc8 "Not Implemented"
; jstr jls_2f43b42fd833d1e7 "..."
; jstr jls_3e679cff5b3a6f6f "Drop"
; jstr jls_43781db5c40ecc39 "save"
; jstr jls_46c48bec0d282018 "up"
; jstr jls_5075140835d0bc50 "process"
; jstr jls_5145d9651a8f34d4 "removeListener"
; jstr jls_5bda814c4aedb126 "Running"
; jstr jls_674989dde38b2494 "getList"
; jstr jls_678d0a4421b60dc5 "Constructor"
; jstr jls_686e697538050e46 "Create"
; jstr jls_6ae6fad9f7fba356 "Command Success"
; jstr jls_716f6b30598ba309 "close"
; jstr jls_74e8333ad11685ff "down"
; jstr jls_7c4f29407893c334 "right"
; jstr jls_7f021a1415b86f2d "end"
; jstr jls_811882fecd5c7618 "left"
; jstr jls_8524de963f07201e "Loading..."
; jstr jls_87557f11575c0ad7 "End"
; jstr jls_88183b946cc5f0e8 "Unknown"
; jstr jls_8bab01028acb0200 "getInstance"
; jstr jls_9de70f6546b2452f "visit"
; jstr jls_a458be0f08b7e4ff "Insert"
; jstr jls_a53108f7543b75ad "run"
; jstr jls_a6122a65eaa676f7 "Start"
; jstr jls_ab428135c2c08fa9 "onEvent"
; jstr jls_b0d0cf9f80227209 "Command Failed"
; jstr jls_b0d4998a26f5b574 "Exception"
; jstr jls_b5eda0a74558a342 "get"
; jstr jls_b9eb1b4185d1c330 "createImage"
; jstr jls_bf450389ac6a61f1 "addListener"
; jstr jls_c424b4614133c28b "toString"
; jstr jls_caecb2aaa2bdb555 "End Runnable"
; jstr jls_ce2c8aed9c2fa0cf "Empty"
; jstr jls_ce74825b5a01c99b "isValid"
; jstr jls_e0016eee696c72e7 "Please Wait Getting Data From Server..."
; jstr jls_e37f0136aa3ffaf1 "init"
; jstr jls_e7bf7d83a37666fd "Please Wait"
; jstr jls_ec211f7c20af43e7 "Add"
; jstr jls_ec4d1eb36b22d197 "load"
; jstr jls_ecfb9f08f09baba9 "cleanup"
; jstr jls_f2a6c498fb90ee34 "Delete"
; jstr jls_f7bd60b75b29d79b "size"


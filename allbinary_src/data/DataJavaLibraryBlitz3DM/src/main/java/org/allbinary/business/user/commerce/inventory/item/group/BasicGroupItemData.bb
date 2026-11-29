; jpackage org.allbinary.business.user.commerce.inventory.item.group
; jclass BasicGroupItemData extends Object
Global BasicGroupItemData__sinit% = 0
Global BasicGroupItemData__sv_ITEM_ONE% = 0
Function BasicGroupItemData__sget_ITEM_ONE%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_ONE
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_ONE%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_ONE = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_TWO% = 0
Function BasicGroupItemData__sget_ITEM_TWO%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_TWO
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_TWO%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_TWO = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_THREE% = 0
Function BasicGroupItemData__sget_ITEM_THREE%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_THREE
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_THREE%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_THREE = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_FOUR% = 0
Function BasicGroupItemData__sget_ITEM_FOUR%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_FOUR
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_FOUR%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_FOUR = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_FIVE% = 0
Function BasicGroupItemData__sget_ITEM_FIVE%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_FIVE
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_FIVE%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_FIVE = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_SIX% = 0
Function BasicGroupItemData__sget_ITEM_SIX%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_SIX
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_SIX%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_SIX = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_SEVEN% = 0
Function BasicGroupItemData__sget_ITEM_SEVEN%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_SEVEN
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_SEVEN%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_SEVEN = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_EIGHT% = 0
Function BasicGroupItemData__sget_ITEM_EIGHT%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_EIGHT
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_EIGHT%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_EIGHT = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_NINE% = 0
Function BasicGroupItemData__sget_ITEM_NINE%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_NINE
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_NINE%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_NINE = v
    Return v
    Return 0
End Function
Global BasicGroupItemData__sv_ITEM_TEN% = 0
Function BasicGroupItemData__sget_ITEM_TEN%()
    BasicGroupItemData__clinit()
    Return BasicGroupItemData__sv_ITEM_TEN
    Return 0
End Function
Function BasicGroupItemData__sset_ITEM_TEN%(v%)
    BasicGroupItemData__clinit()
    BasicGroupItemData__sv_ITEM_TEN = v
    Return v
    Return 0
End Function
Function BasicGroupItemData__clinit%()
    If (BasicGroupItemData__sinit <> 0) Then
        Return 0
    EndIf
    BasicGroupItemData__sinit = 1
    Object__clinit()
    BasicGroupItemData__sv_ITEM_ONE = jr_str(jls_8f08588c26f99ff9)
    BasicGroupItemData__sv_ITEM_TWO = jr_str(jls_b0f818264f60bd8d)
    BasicGroupItemData__sv_ITEM_THREE = jr_str(jls_e6fcc7a1b307ac6b)
    BasicGroupItemData__sv_ITEM_FOUR = jr_str(jls_2695c552ea562129)
    BasicGroupItemData__sv_ITEM_FIVE = jr_str(jls_25f6b5ea29c5cda9)
    BasicGroupItemData__sv_ITEM_SIX = jr_str(jls_81de66bcea864110)
    BasicGroupItemData__sv_ITEM_SEVEN = jr_str(jls_a7ebd0805c4bb810)
    BasicGroupItemData__sv_ITEM_EIGHT = jr_str(jls_f52304e888036d9c)
    BasicGroupItemData__sv_ITEM_NINE = jr_str(jls_50402f732eb7e047)
    BasicGroupItemData__sv_ITEM_TEN = jr_str(jls_c2d8fd4b16ed69c4)
    Return 0
    Return 0
End Function
Function BasicGroupItemData__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicGroupItemData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicGroupItemData__initFields(this)
    Return 0
End Function
Function BasicGroupItemData__new_0%()
    Local this%
    BasicGroupItemData__clinit()
    this = jnew(jcid_BasicGroupItemData, jsize_BasicGroupItemData)
    BasicGroupItemData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_25f6b5ea29c5cda9 "BASICGROUPITEM_FIVE"
; jstr jls_2695c552ea562129 "BASICGROUPITEM_FOUR"
; jstr jls_50402f732eb7e047 "BASICGROUPITEM_NINE"
; jstr jls_81de66bcea864110 "BASICGROUPITEM_SIX"
; jstr jls_8f08588c26f99ff9 "BASICGROUPITEM_ONE"
; jstr jls_a7ebd0805c4bb810 "BASICGROUPITEM_SEVEN"
; jstr jls_b0f818264f60bd8d "BASICGROUPITEM_TWO"
; jstr jls_c2d8fd4b16ed69c4 "BASICGROUPITEM_TEN"
; jstr jls_e6fcc7a1b307ac6b "BASICGROUPITEM_THREE"
; jstr jls_f52304e888036d9c "BASICGROUPITEM_EIGHT"


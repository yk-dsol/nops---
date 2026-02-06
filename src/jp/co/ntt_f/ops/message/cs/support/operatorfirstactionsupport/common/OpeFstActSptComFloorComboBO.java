package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] フロアコンボリストです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 尹 星晋 初版
 */
public class OpeFstActSptComFloorComboBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComFloorComboBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;
    /**
     * フロア名称です。
     */
    private String floorNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComFloorComboBO() {
        super();
    }

    /**
     * <p>[概 要] フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }
    /**
     * <p>[概 要] フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }
    /**
     * <p>[概 要] フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }
    /**
     * <p>[概 要] フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }
}

/*
 * $Log: OpeFstActSptComFloorComboBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


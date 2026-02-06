package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.SubordntCheckInfo;


/**
 * <p>[概 要] 診断情報表示画面の設備・号器コンボボックスのアイテムです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2006/09/08 CWK2-0133 MA 対応</p>
 * <p>[履 歴] 2007/01/25 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/09/08 野崎 啓史 CWK2-0133 MA 故障対応
 * @author 2007/01/25 野崎 啓史 v2_2-22 変更
 */
public final class CheckInfoDispComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDispComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 従属診断情報です。
     */
    private SubordntCheckInfo subordntCheckInfo;

    //v2_2-22 削除開始
    ///**
    // * メッセージ内容です。
    // */
    //private String messageNyu;
    //v2_2-22 削除終了

    /**
     * 診断情報２です。
     */
    private List shindan2 = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubordntCheckInfo 従属診断情報
     */
    public CheckInfoDispComboBoxItem(SubordntCheckInfo newSubordntCheckInfo) {

        super(null);

        super.view = createEquipGokiText(newSubordntCheckInfo);

        this.subordntCheckInfo = newSubordntCheckInfo;
    }

    /**
     * <p>[概 要] 診断情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindan2 診断２
     */
    void add(String newShindan2) {
        shindan2.add(newShindan2);
    }

    /**
     * <p>[概 要] 診断２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断２
     */
    String[] getShindan2() {
        return (String[]) shindan2.toArray(new String[shindan2.size()]);
    }

    /**
     * <p>[概 要] 従属診断情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 従属診断情報
     */
    public SubordntCheckInfo getSubordntCheckInfo() {

        return subordntCheckInfo;
    }


    /**
     * <p>[概 要] 設備・号器コンボボックスに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 監視装置名称(共有) + " " + 監視装置名称(固有) + " " + 号器に編集します。
     * また、号器は63バイト目の ZZZ9 に編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSubordntCheckInfo 従属診断情報
     * @return 設備・号器コンボボックスに表示させるテキスト
     */
    private static String createEquipGokiText(
        SubordntCheckInfo newSubordntCheckInfo) {

        StringBuffer equip = new StringBuffer();

        if (newSubordntCheckInfo.getSotNm1() != null) {
            equip.append(newSubordntCheckInfo.getSotNm1());
        }
        equip.append(" ");
        if (newSubordntCheckInfo.getSotNm2() != null) {
            equip.append(newSubordntCheckInfo.getSotNm2());
        }

        equip.append(" ");

        String goki;
        if (newSubordntCheckInfo.getGoki() != NullValueConstants.INT_NULL) {

            goki = String.valueOf(newSubordntCheckInfo.getGoki());
        } else {

            goki = "";
        }

        return StringUtil.rightPadding(equip.toString(), " ", 62)
            + StringUtil.leftPadding(goki, " ", 4);
    }

    /**
     * <p>[概 要] この設備・号器コンボボックスのアイテムの監視装置ＩＤ、
     *            子監視装置ＩＤと引数の監視装置ＩＤ、子監視装置ＩＤ、
     *            が等しいかどうかを判定します。</p>
     * <p>[詳 細] この判定で等しい場合は true、そうでない場合は false を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     * @param koSotiId 子監視装置ＩＤ
     * @return 等しい場合は true
     */
    public boolean equalEquipGokiStat(String sotiId, String koSotiId) {

        if (subordntCheckInfo.getKoSotiId() == null && koSotiId == null) {
            if (subordntCheckInfo.getSotiId() == null && sotiId == null) {
                return true;
            }
            if (subordntCheckInfo.getSotiId() == null || sotiId == null) {
                return false;
            }
            if (subordntCheckInfo.getSotiId().equals(sotiId)) {
                return true;
            }
        } else if (subordntCheckInfo.getKoSotiId() == null || koSotiId == null) {
            return false;
        } else if (subordntCheckInfo.getKoSotiId().equals(koSotiId)) {
            if (subordntCheckInfo.getSotiId() == null && sotiId == null) {
                return true;
            }
            if (subordntCheckInfo.getSotiId() == null || sotiId == null) {
                return false;
            }
            if (subordntCheckInfo.getSotiId().equals(sotiId)) {
                return true;
            }
        }

        return false;
    }

    /**
     * <p>[概 要] この診断情報単位コンボボックスの子監視装置IDが引数の診断情報単位と等しいかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/25 v2_2-22 追加</p>
     * @param checkInfoUnit 診断情報単位
     * @return 等しい場合は true
     */
    public boolean equalEquipGokiStat(String checkInfoUnit) {

        if (checkInfoUnit != null
                && subordntCheckInfo.getKoSotiId() != null
                && subordntCheckInfo.getKoSotiId().equals(checkInfoUnit)) {
            return true;
        }
        return false;
    }

    //v2_2-22 削除開始
    ///**
    // * <p>[概 要] メッセージ内容を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return メッセージ内容
    // */
    //public String getMessageNyu() {

    //    return messageNyu;
    //}

    ///**
    // * <p>[概 要] メッセージ内容を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newMessageNyu メッセージ内容
    // */
    //public void setMessageNyu(String newMessageNyu) {

    //    messageNyu = newMessageNyu;
    //}
    //v2_2-22 削除終了
}

/*
 * $Log: CheckInfoDispComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
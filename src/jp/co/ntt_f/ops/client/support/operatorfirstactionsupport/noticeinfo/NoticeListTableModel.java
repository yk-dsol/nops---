package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

// CWII-1704 SI 追加開始
import java.lang.Character.UnicodeBlock;

import java.text.StringCharacterIterator;
// CWII-1704 SI 追加終了
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.DefaultTableModel;
// CWII-1704 SI 削除行
//import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWII-1704 SI 追加行
import jp.co.ntt_f.ops.client.base.util.ClientUtil;


/**
 * <p>[概 要] アラームペイン表示テーブルデータへ変換するクラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/16 v3_2-35 新規
 *            2012/10/11 CWII-1704 SIバグ修正</p>
 * <p>Copyright(c) 2008, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/16 方頴慧 初版
 * @author 2012/10/11 林 範そく CWII-1704 SIバグ修正
 */
public class NoticeListTableModel extends DefaultTableModel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeListTableModel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * アラーム通知情報リストです。
     */
    private List infoList;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnNames テーブルヘッダ
     */
    public NoticeListTableModel(String[] columnNames) {
        super(columnNames, 0);
        infoList = new ArrayList();
    }

    /**
     * <p>[概 要] アラームリストペインのテーブル件数を返すです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報件数
     */
    public int getRowCount() {
        int rowCount = 0;
        if (infoList != null && infoList.size() > 0) {
            rowCount = infoList.size();
        }
        return rowCount;
    }

    /**
     * <p>[概 要] アラームペインのテーブル表示内容を返すです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row テーブル行
     * @param col テーブル列
     * @return 警報表示内容
     */
    public Object getValueAt(int row, int col) {
        NoticeKnniCommonInfo alarm = new NoticeKnniCommonInfo();
        if (infoList != null && infoList.size() > 0) {
            alarm = (NoticeKnniCommonInfo)infoList.get(row);
        }
        StringBuffer temp = new StringBuffer();

        if (col == 0) {
            // アラーム名称表示カラム
            // CWII-1704 SI 修正行
            //temp.append(StringUtil.rightPadding(alarm.getNoticeInfoNm(), "　", 32));
            temp.append(insertEnter(alarm.getNoticeInfoNm()));
            return temp.toString();
        } else if (col == 1) {
            // 通知日時表示カラム
            return NoticeInfoFormatUtil.formatDate(alarm.getInfoTime());

        } else {
            return temp.toString();
        }
    }

    /**
     * <p> [概 要] アラーム名称に改行を挿入します。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] 特にありません。</p>
     * <p> [履 歴] 2012/10/11 CWII-1704 SI修正により追加</p>
     * @param alarmNm アラーム名称
     * @return 改行を挿入したアラーム名称
     */
    private String insertEnter(String alarmNm) {

        if (alarmNm == null || alarmNm.length() == 0) {
            return alarmNm;
        }

        StringCharacterIterator iter = new StringCharacterIterator(alarmNm);
        StringBuffer alarmNmBuf = new StringBuffer();
        int l = 0;
        for (; iter.current() != StringCharacterIterator.DONE; iter.next()) {
            char ch = iter.current();
            if (Character.UnicodeBlock.of(ch) != UnicodeBlock.BASIC_LATIN) {
                // 全角文字の場合
                l += 2;
            } else {
                // 半角文字の場合
                l += 1;
            }

            if (l > 16) {
                // 16バイトの後に改行文字を挿入します。
                alarmNmBuf.append(ClientUtil.LINE_SEPARATOR);
                if (Character.UnicodeBlock.of(ch) != UnicodeBlock.BASIC_LATIN) {
                    l = 2;
                } else {
                    l = 1;
                }
            }
            alarmNmBuf.append(ch);
        }

        if (alarmNmBuf.toString().indexOf(ClientUtil.LINE_SEPARATOR) == -1) {
            // 改行文字が含まれていない場合はアラーム名称が16バイト以下であることなので
            // 画面に2行表示させるため、改行文字を挿入します。
            alarmNmBuf.append(ClientUtil.LINE_SEPARATOR);
        }

        return alarmNmBuf.toString();
    }

    /**
     * <p>[概 要] アラームペインのテーブル行表示内容の情報を返すです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index テーブル行
     * @return テーブル行内容情報
     */
    public NoticeKnniCommonInfo getKeihoOfAlarm(int index) {
        if (infoList != null && infoList.size() > 0) {
            return (NoticeKnniCommonInfo) infoList.get(index);
        }
       return null;
    }
    /**
     * <p>[概 要] 警報リスト初期化。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList 初期化リスト
     */
    public void initList(List newList) {

        infoList.clear();
        if (newList != null) {
            infoList.addAll(newList);
        }
    }
}
/*
 * $Log: NoticeListTableModel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
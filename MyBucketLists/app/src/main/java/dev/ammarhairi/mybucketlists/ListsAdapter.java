package dev.ammarhairi.mybucketlists;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ListsAdapter extends RecyclerView.Adapter<ListsAdapter.ViewHolder> {

    private ViewLists[] lists;

    public ListsAdapter(ViewLists[] lists) {
        this.lists = lists;
    }


    @Override
    public int getItemCount() {
        return lists.length;
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.lists, parent, false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        holder.bind(lists[position]);

    }

   static class ViewHolder extends RecyclerView.ViewHolder {

        private TextView title;
        private TextView desc;
        private ImageView image;

       public ViewHolder(@NonNull View itemView) {
           super(itemView);
           title = itemView.findViewById(R.id.text_view_project_title);
           desc = itemView.findViewById(R.id.text_view_project_desc);
           image = itemView.findViewById(R.id.image_view_project_icon);
       }

       public void bind(ViewLists lists) {
           title.setText(lists.title);
           desc.setText(lists.desc);
           image.setImageResource(lists.image);
       }
   }

}
